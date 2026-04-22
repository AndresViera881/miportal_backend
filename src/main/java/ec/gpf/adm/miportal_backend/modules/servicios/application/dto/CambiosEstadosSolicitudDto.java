package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

import java.util.Date;

/** DTO para CambiosEstadosSolicitudResponse. */
public class CambiosEstadosSolicitudDto {
    private Long   codigo;
    private Long   codigoSolicitudColaborador;
    private Long   codigoEstadoSolicitud;
    private String nombreUsuario;
    private String descripcionEstado;
    private Date fecha;
    private String comentario;
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public Long getCodigoSolicitudColaborador() { return codigoSolicitudColaborador; }
    public void setCodigoSolicitudColaborador(Long v) { this.codigoSolicitudColaborador = v; }
    public Long getCodigoEstadoSolicitud() { return codigoEstadoSolicitud; }
    public void setCodigoEstadoSolicitud(Long v) { this.codigoEstadoSolicitud = v; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }
    public String getDescripcionEstado() { return descripcionEstado; }
    public void setDescripcionEstado(String v) { this.descripcionEstado = v; }
    public Date getFecha() { return fecha; }
    public void setFecha(Date v) { this.fecha = v; }
    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }
}
