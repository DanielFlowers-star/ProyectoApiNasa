\
<%@ page contentType="text/html; charset=UTF-8" %>
<!doctype html>
<html lang="es">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Space Images API - NASA APOD</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.datatables.net/1.13.7/css/dataTables.bootstrap5.min.css" rel="stylesheet"/>
</head>
<body class="bg-light">
<div class="container py-4">
  <h1 class="mb-3">Galería Personal de Imágenes Espaciales (NASA APOD)</h1>
  <p class="text-muted">Seleccione una fecha, consulte la NASA APOD y guarde el registro en su galería.</p>

  <div class="card mb-4">
    <div class="card-body">
      <form id="form-apod" class="row g-3">
        <div class="col-md-3">
          <label class="form-label">Fecha (APOD)</label>
          <input type="date" id="fechaApod" class="form-control" required>
        </div>
        <div class="col-md-3">
          <label class="form-label">Código Registro</label>
          <input type="text" id="codigoRegistro" class="form-control" placeholder="APOD-YYYYMMDD" required>
        </div>
        <div class="col-md-3">
          <label class="form-label">Nombre Astrónomo</label>
          <input type="text" id="nombreAstronomo" class="form-control">
        </div>
        <div class="col-md-3">
          <label class="form-label">Email Astrónomo</label>
          <input type="email" id="emailAstronomo" class="form-control">
        </div>

        <div class="col-md-3">
          <label class="form-label">Categoría</label>
          <select id="categoria" class="form-select">
            <option value="">-</option>
            <option>Nebulosa</option>
            <option>Galaxia</option>
            <option>Planeta</option>
            <option>Estrella</option>
            <option>Cometa</option>
            <option>Otro</option>
          </select>
        </div>
        <div class="col-md-3">
          <label class="form-label">Calificación (1-10)</label>
          <input type="number" id="calificacion" class="form-control" min="1" max="10">
        </div>
        <div class="col-md-3">
          <label class="form-label">Favorito</label>
          <select id="favorito" class="form-select">
            <option value="">-</option>
            <option value="true">Sí</option>
            <option value="false">No</option>
          </select>
        </div>
        <div class="col-md-3">
          <label class="form-label">Fecha Descarga</label>
          <input type="date" id="fechaDescarga" class="form-control">
        </div>
        <div class="col-12">
          <label class="form-label">Comentarios</label>
          <textarea id="comentarios" class="form-control" rows="2"></textarea>
        </div>

        <div class="col-12 d-flex gap-2">
          <button type="button" id="btnConsultar" class="btn btn-primary">Consultar NASA APOD</button>
          <button type="submit" class="btn btn-success">Guardar Registro</button>
        </div>
      </form>
    </div>
  </div>

  <div id="apod-result" class="row g-3 mb-4" style="display:none;">
    <div class="col-md-6">
      <img id="apod-img" class="img-fluid rounded shadow-sm" alt="APOD">
      <div class="mt-2"><a id="apod-hd" href="#" target="_blank">Ver en HD</a></div>
    </div>
    <div class="col-md-6">
      <h3 id="apod-title"></h3>
      <p><small class="text-muted">Media: <span id="apod-type"></span></small></p>
      <p id="apod-explicacion"></p>
      <p><small id="apod-copyright"></small></p>
    </div>
  </div>

  <div class="card">
    <div class="card-body">
      <table id="tabla" class="table table-striped" style="width:100%">
        <thead>
          <tr>
            <th>ID</th>
            <th>Código</th>
            <th>Título</th>
            <th>Fecha</th>
            <th>Categoría</th>
            <th>Favorito</th>
            <th>Acciones</th>
          </tr>
        </thead>
        <tbody></tbody>
      </table>
    </div>
  </div>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="https://cdn.datatables.net/1.13.7/js/jquery.dataTables.min.js"></script>
<script src="https://cdn.datatables.net/1.13.7/js/dataTables.bootstrap5.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
<script src="js/app.js"></script>
</body>
</html>
