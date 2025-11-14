
package sena.adso.servlet;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import sena.adso.dao.SpaceImageDAO;
import sena.adso.dao.SpaceImageDAOImpl;
import sena.adso.model.SpaceImageRecord;
import sena.adso.util.LocalDateAdapter;
import sena.adso.util.LocalDateTimeAdapter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet(name = "SpaceImageServlet", urlPatterns = {"/spaceimage"})
public class SpaceImageServlet extends HttpServlet {

    private final SpaceImageDAO dao = new SpaceImageDAOImpl();
    private final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
            .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
            .create();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        String action = req.getParameter("action");
        if (action == null) action = "getAll";

        try (PrintWriter out = resp.getWriter()) {
            switch (action) {
                case "getAll":
                    out.print(gson.toJson(dao.getAll()));
                    break;
                case "getById":
                    int id = Integer.parseInt(req.getParameter("id"));
                    out.print(gson.toJson(dao.getById(id)));
                    break;
                case "search":
                    String q = req.getParameter("query");
                    out.print(gson.toJson(dao.search(q == null ? "" : q)));
                    break;
                case "getExternal":
                    String date = req.getParameter("date"); // yyyy-MM-dd
                    out.print(fetchApod(date));
                    break;
                default:
                    resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    out.print("{\"success\":false,\"message\":\"Acción no válida\"}");
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "create";
        resp.setContentType("application/json;charset=UTF-8");

        try (PrintWriter out = resp.getWriter()) {
            if ("create".equals(action)) {
                SpaceImageRecord e = parseRecord(req);
                boolean ok = dao.create(e);
                Map<String, Object> r = new HashMap<>();
                r.put("success", ok);
                r.put("message", ok ? "Creado" : "No se pudo crear");
                out.print(gson.toJson(r));
            } else if ("update".equals(action)) {
                SpaceImageRecord e = parseRecord(req);
                e.setId(Integer.parseInt(req.getParameter("id")));
                boolean ok = dao.update(e);
                Map<String, Object> r = new HashMap<>();
                r.put("success", ok);
                r.put("message", ok ? "Actualizado" : "No se pudo actualizar");
                out.print(gson.toJson(r));
            } else {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("{\"success\":false,\"message\":\"Acción no válida\"}");
            }
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            int id = Integer.parseInt(req.getParameter("id"));
            boolean ok = dao.delete(id);
            Map<String, Object> r = new HashMap<>();
            r.put("success", ok);
            r.put("message", ok ? "Eliminado" : "No se pudo eliminar");
            out.print(new Gson().toJson(r));
        }
    }

    private SpaceImageRecord parseRecord(HttpServletRequest req) {
        SpaceImageRecord e = new SpaceImageRecord();
        e.setCodigoRegistro(req.getParameter("codigoRegistro"));
        e.setTitulo(req.getParameter("titulo"));
        String fecha = req.getParameter("fecha");
        e.setFecha(fecha != null && !fecha.isEmpty() ? LocalDate.parse(fecha) : null);
        e.setExplicacion(req.getParameter("explicacion"));
        e.setUrlImagen(req.getParameter("urlImagen"));
        e.setUrlHD(req.getParameter("urlHD"));
        e.setMediaType(req.getParameter("mediaType"));
        e.setCopyright(req.getParameter("copyright"));
        e.setNombreAstronomo(req.getParameter("nombreAstronomo"));
        e.setEmailAstronomo(req.getParameter("emailAstronomo"));
        e.setCategoria(req.getParameter("categoria"));
        String cal = req.getParameter("calificacion");
        if (cal != null && !cal.isEmpty()) e.setCalificacion(Integer.parseInt(cal));
        e.setComentarios(req.getParameter("comentarios"));
        String fav = req.getParameter("favorito");
        e.setFavorito(fav != null ? Boolean.parseBoolean(fav) : null);
        String fd = req.getParameter("fechaDescarga");
        e.setFechaDescarga(fd != null && !fd.isEmpty() ? LocalDate.parse(fd) : null);
        e.setFechaRegistro(LocalDateTime.now());
        return e;
    }

    private String fetchApod(String date) throws IOException {
        // Prefer env var NASA_API_KEY if present, else "DEMO_KEY"
        String apiKey = System.getenv().getOrDefault("NASA_API_KEY", "DEMO_KEY");
        String endpoint = "https://api.nasa.gov/planetary/apod?api_key=" + apiKey + (date != null ? "&date=" + date : "");
        URL url = new URL(endpoint);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Accept", "application/json");
        int code = conn.getResponseCode();
        BufferedReader br = new BufferedReader(new InputStreamReader(code >= 200 && code < 300 ? conn.getInputStream() : conn.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) sb.append(line);
        br.close();
        return sb.toString();
    }
}
