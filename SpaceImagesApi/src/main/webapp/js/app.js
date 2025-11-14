
$(function(){
  const table = $('#tabla').DataTable({
    ajax: { url: 'spaceimage?action=getAll', dataSrc: '' },
    columns: [
      { data: 'id' },
      { data: 'codigoRegistro' },
      { data: 'titulo' },
      { data: 'fecha' },
      { data: 'categoria' },
      { data: 'favorito', render: d => d ? 'Sí' : 'No' },
      { data: null, render: (row)=>`
        <button class="btn btn-sm btn-outline-primary btn-editar" data-id="${row.id}">Editar</button>
        <button class="btn btn-sm btn-outline-danger btn-eliminar" data-id="${row.id}">Eliminar</button>
      `}
    ]
  });

  function refresh(){ table.ajax.reload(null,false); }

  $('#btnConsultar').on('click', function(){
    const date = $('#fechaApod').val();
    if(!date){ Swal.fire('Fecha requerida','Selecciona la fecha de APOD.','warning'); return; }
    $.getJSON('spaceimage?action=getExternal&date='+date, function(r){
      if(r && r.url){
        $('#apod-result').show();
        $('#apod-img').attr('src', r.url);
        $('#apod-hd').attr('href', r.hdurl || r.url);
        $('#apod-title').text(r.title || '');
        $('#apod-type').text(r.media_type || '');
        $('#apod-explicacion').text(r.explanation || '');
        $('#apod-copyright').text(r.copyright ? '© '+r.copyright : '');

        // precargar campos del formulario
        $('#codigoRegistro').val('APOD-'+date.replaceAll('-',''));
        $('#calificacion').val('10');
        $('#favorito').val('true');
        $('#comentarios').val('Guardado desde APOD');
      } else {
        Swal.fire('Error','No se obtuvo respuesta de NASA','error');
      }
    }).fail(function(xhr){
      Swal.fire('Error', 'Fallo consultando APOD: '+xhr.responseText, 'error');
    });
  });

  $('#form-apod').on('submit', function(e){
    e.preventDefault();
    const payload = {
      codigoRegistro: $('#codigoRegistro').val(),
      titulo: $('#apod-title').text(),
      fecha: $('#fechaApod').val(),
      explicacion: $('#apod-explicacion').text(),
      urlImagen: $('#apod-img').attr('src'),
      urlHD: $('#apod-hd').attr('href'),
      mediaType: $('#apod-type').text(),
      copyright: $('#apod-copyright').text(),
      nombreAstronomo: $('#nombreAstronomo').val(),
      emailAstronomo: $('#emailAstronomo').val(),
      categoria: $('#categoria').val(),
      calificacion: $('#calificacion').val(),
      comentarios: $('#comentarios').val(),
      favorito: $('#favorito').val(),
      fechaDescarga: $('#fechaDescarga').val()
    };
    $.ajax({
      url: 'spaceimage?action=create',
      method: 'POST',
      data: payload,
      success: function(r){
        Swal.fire('OK', 'Registro guardado', 'success');
        refresh();
      },
      error: function(){ Swal.fire('Error','No se pudo guardar','error'); }
    });
  });

  $('#tabla').on('click', '.btn-eliminar', function(){
    const id = $(this).data('id');
    Swal.fire({
      title: '¿Eliminar?',
      text: 'Esta acción no se puede deshacer.',
      icon: 'warning', showCancelButton: true
    }).then(res=>{
      if(res.isConfirmed){
        $.ajax({ url: 'spaceimage?id='+id, method: 'DELETE' })
          .done(()=>{ Swal.fire('Eliminado','','success'); refresh(); })
          .fail(()=>{ Swal.fire('Error','No se pudo eliminar','error'); });
      }
    });
  });

  $('#tabla').on('click', '.btn-editar', function(){
    const id = $(this).data('id');
    $.getJSON('spaceimage?action=getById&id='+id, function(r){
      if(!r){ Swal.fire('Error','No se encontró','error'); return; }
      $('#codigoRegistro').val(r.codigoRegistro||'');
      $('#fechaApod').val(r.fecha||'');
      $('#comentarios').val(r.comentarios||'');
      $('#categoria').val(r.categoria||'');
      $('#calificacion').val(r.calificacion||'');
      $('#favorito').val(String(r.favorito));
      $('#nombreAstronomo').val(r.nombreAstronomo||'');
      $('#emailAstronomo').val(r.emailAstronomo||'');
      // Guardar cambios
      Swal.fire({
        title: 'Guardar cambios',
        input: 'text',
        inputLabel: 'Nuevo título',
        inputValue: r.titulo || '',
        showCancelButton: true
      }).then(res=>{
        if(res.isConfirmed){
          const payload = {
            codigoRegistro: $('#codigoRegistro').val(),
            titulo: res.value,
            fecha: $('#fechaApod').val(),
            explicacion: r.explicacion || '',
            urlImagen: r.urlImagen || '',
            urlHD: r.urlHD || '',
            mediaType: r.mediaType || '',
            copyright: r.copyright || '',
            nombreAstronomo: $('#nombreAstronomo').val(),
            emailAstronomo: $('#emailAstronomo').val(),
            categoria: $('#categoria').val(),
            calificacion: $('#calificacion').val(),
            comentarios: $('#comentarios').val(),
            favorito: $('#favorito').val(),
            fechaDescarga: $('#fechaDescarga').val()
          };
          $.ajax({ url: 'spaceimage?action=update&id='+id, method: 'POST', data: payload })
            .done(()=>{ Swal.fire('Actualizado','','success'); refresh(); })
            .fail(()=>{ Swal.fire('Error','No se pudo actualizar','error'); });
        }
      });
    });
  });

});
