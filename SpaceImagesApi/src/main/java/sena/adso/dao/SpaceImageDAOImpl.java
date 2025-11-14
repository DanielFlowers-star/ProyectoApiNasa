
package sena.adso.dao;

import sena.adso.model.SpaceImageRecord;
import sena.adso.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SpaceImageDAOImpl implements SpaceImageDAO {

    private SpaceImageRecord map(ResultSet rs) throws SQLException {
        SpaceImageRecord e = new SpaceImageRecord();
        e.setId(rs.getInt("id"));
        e.setCodigoRegistro(rs.getString("codigoRegistro"));
        e.setTitulo(rs.getString("titulo"));
        Date f = rs.getDate("fecha");
        e.setFecha(f != null ? f.toLocalDate() : null);
        e.setExplicacion(rs.getString("explicacion"));
        e.setUrlImagen(rs.getString("urlImagen"));
        e.setUrlHD(rs.getString("urlHD"));
        e.setMediaType(rs.getString("mediaType"));
        e.setCopyright(rs.getString("copyright"));
        e.setNombreAstronomo(rs.getString("nombreAstronomo"));
        e.setEmailAstronomo(rs.getString("emailAstronomo"));
        e.setCategoria(rs.getString("categoria"));
        e.setCalificacion((Integer)rs.getObject("calificacion"));
        e.setComentarios(rs.getString("comentarios"));
        e.setFavorito(rs.getBoolean("favorito"));
        Date fd = rs.getDate("fechaDescarga");
        e.setFechaDescarga(fd != null ? fd.toLocalDate() : null);
        Timestamp fr = rs.getTimestamp("fechaRegistro");
        e.setFechaRegistro(fr != null ? fr.toLocalDateTime() : null);
        return e;
    }

    @Override
    public List<SpaceImageRecord> getAll() {
        List<SpaceImageRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM space_image ORDER BY id DESC";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public SpaceImageRecord getById(int id) {
        String sql = "SELECT * FROM space_image WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public boolean create(SpaceImageRecord e) {
        String sql = "INSERT INTO space_image (codigoRegistro,titulo,fecha,explicacion,urlImagen,urlHD,mediaType,copyright," +
                "nombreAstronomo,emailAstronomo,categoria,calificacion,comentarios,favorito,fechaDescarga,fechaRegistro) " +
                "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getCodigoRegistro());
            ps.setString(2, e.getTitulo());
            ps.setObject(3, e.getFecha());
            ps.setString(4, e.getExplicacion());
            ps.setString(5, e.getUrlImagen());
            ps.setString(6, e.getUrlHD());
            ps.setString(7, e.getMediaType());
            ps.setString(8, e.getCopyright());
            ps.setString(9, e.getNombreAstronomo());
            ps.setString(10, e.getEmailAstronomo());
            ps.setString(11, e.getCategoria());
            if (e.getCalificacion()==null) ps.setNull(12, Types.INTEGER); else ps.setInt(12, e.getCalificacion());
            ps.setString(13, e.getComentarios());
            if (e.getFavorito()==null) ps.setNull(14, Types.BOOLEAN); else ps.setBoolean(14, e.getFavorito());
            ps.setObject(15, e.getFechaDescarga());
            ps.setObject(16, e.getFechaRegistro() != null ? e.getFechaRegistro() : LocalDateTime.now());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) { ex.printStackTrace(); return false; }
    }

    @Override
    public boolean update(SpaceImageRecord e) {
        String sql = "UPDATE space_image SET codigoRegistro=?, titulo=?, fecha=?, explicacion=?, urlImagen=?, urlHD=?, mediaType=?, copyright=?, " +
                "nombreAstronomo=?, emailAstronomo=?, categoria=?, calificacion=?, comentarios=?, favorito=?, fechaDescarga=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getCodigoRegistro());
            ps.setString(2, e.getTitulo());
            ps.setObject(3, e.getFecha());
            ps.setString(4, e.getExplicacion());
            ps.setString(5, e.getUrlImagen());
            ps.setString(6, e.getUrlHD());
            ps.setString(7, e.getMediaType());
            ps.setString(8, e.getCopyright());
            ps.setString(9, e.getNombreAstronomo());
            ps.setString(10, e.getEmailAstronomo());
            ps.setString(11, e.getCategoria());
            if (e.getCalificacion()==null) ps.setNull(12, Types.INTEGER); else ps.setInt(12, e.getCalificacion());
            ps.setString(13, e.getComentarios());
            if (e.getFavorito()==null) ps.setNull(14, Types.BOOLEAN); else ps.setBoolean(14, e.getFavorito());
            ps.setObject(15, e.getFechaDescarga());
            ps.setInt(16, e.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) { ex.printStackTrace(); return false; }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM space_image WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) { ex.printStackTrace(); return false; }
    }

    @Override
    public List<SpaceImageRecord> search(String query) {
        List<SpaceImageRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM space_image WHERE titulo LIKE ? OR categoria LIKE ? ORDER BY id DESC";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            String q = "%" + query + "%";
            ps.setString(1, q);
            ps.setString(2, q);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
