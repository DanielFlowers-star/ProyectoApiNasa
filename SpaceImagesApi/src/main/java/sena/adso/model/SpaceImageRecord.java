
package sena.adso.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class SpaceImageRecord implements Serializable {
    private Integer id;
    private String codigoRegistro;
    private String titulo;
    private LocalDate fecha;
    private String explicacion;
    private String urlImagen;
    private String urlHD;
    private String mediaType;
    private String copyright;
    private String nombreAstronomo;
    private String emailAstronomo;
    private String categoria;     // Nebulosa, Galaxia, etc.
    private Integer calificacion; // 1-10
    private String comentarios;
    private Boolean favorito;
    private LocalDate fechaDescarga;
    private LocalDateTime fechaRegistro;

    public SpaceImageRecord(){}

    public SpaceImageRecord(Integer id, String codigoRegistro, String titulo, LocalDate fecha, String explicacion,
                            String urlImagen, String urlHD, String mediaType, String copyright,
                            String nombreAstronomo, String emailAstronomo, String categoria,
                            Integer calificacion, String comentarios, Boolean favorito,
                            LocalDate fechaDescarga, LocalDateTime fechaRegistro) {
        this.id = id;
        this.codigoRegistro = codigoRegistro;
        this.titulo = titulo;
        this.fecha = fecha;
        this.explicacion = explicacion;
        this.urlImagen = urlImagen;
        this.urlHD = urlHD;
        this.mediaType = mediaType;
        this.copyright = copyright;
        this.nombreAstronomo = nombreAstronomo;
        this.emailAstronomo = emailAstronomo;
        this.categoria = categoria;
        this.calificacion = calificacion;
        this.comentarios = comentarios;
        this.favorito = favorito;
        this.fechaDescarga = fechaDescarga;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters & Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCodigoRegistro() { return codigoRegistro; }
    public void setCodigoRegistro(String codigoRegistro) { this.codigoRegistro = codigoRegistro; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getExplicacion() { return explicacion; }
    public void setExplicacion(String explicacion) { this.explicacion = explicacion; }
    public String getUrlImagen() { return urlImagen; }
    public void setUrlImagen(String urlImagen) { this.urlImagen = urlImagen; }
    public String getUrlHD() { return urlHD; }
    public void setUrlHD(String urlHD) { this.urlHD = urlHD; }
    public String getMediaType() { return mediaType; }
    public void setMediaType(String mediaType) { this.mediaType = mediaType; }
    public String getCopyright() { return copyright; }
    public void setCopyright(String copyright) { this.copyright = copyright; }
    public String getNombreAstronomo() { return nombreAstronomo; }
    public void setNombreAstronomo(String nombreAstronomo) { this.nombreAstronomo = nombreAstronomo; }
    public String getEmailAstronomo() { return emailAstronomo; }
    public void setEmailAstronomo(String emailAstronomo) { this.emailAstronomo = emailAstronomo; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public Integer getCalificacion() { return calificacion; }
    public void setCalificacion(Integer calificacion) { this.calificacion = calificacion; }
    public String getComentarios() { return comentarios; }
    public void setComentarios(String comentarios) { this.comentarios = comentarios; }
    public Boolean getFavorito() { return favorito; }
    public void setFavorito(Boolean favorito) { this.favorito = favorito; }
    public LocalDate getFechaDescarga() { return fechaDescarga; }
    public void setFechaDescarga(LocalDate fechaDescarga) { this.fechaDescarga = fechaDescarga; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    @Override
    public String toString() {
        return "SpaceImageRecord{" +
                "id=" + id +
                ", codigoRegistro='" + codigoRegistro + '\'' +
                ", titulo='" + titulo + '\'' +
                ", fecha=" + fecha +
                ", urlImagen='" + urlImagen + '\'' +
                '}';
    }
}
