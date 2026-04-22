package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

import java.util.Date;

/** DTO para CelularesEmpleadosResponse. */
public class CelularesEmpleadosDto {
    private String numeroCelular;
    private Long   codigoPersona;
    private String aceptacion;
    private Date   fechaAceptacion;
    private Date   fechaRenovacion;
    private String modeloEquipo;
    private Long   codigoEstadoCelular;
    private String descripcionEstadoCelular;
    private Long   codigoProveedor;
    private String razonSocialProveedor;
    private String activo;
    private String usuarioModificacion;
    private Date   fechaModificacion;
    private Long   ultimoEstadoCelular;
    private String comentario;
    private String descripcionUltimoEstado;
    private Long   codigoUltimoEstadoCelular;
    private Long   codigoSolicitud;
    public String getNumeroCelular() { return numeroCelular; }
    public void setNumeroCelular(String v) { this.numeroCelular = v; }
    public Long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(Long v) { this.codigoPersona = v; }
    public String getAceptacion() { return aceptacion; }
    public void setAceptacion(String v) { this.aceptacion = v; }
    public Date getFechaAceptacion() { return fechaAceptacion; }
    public void setFechaAceptacion(Date v) { this.fechaAceptacion = v; }
    public Date getFechaRenovacion() { return fechaRenovacion; }
    public void setFechaRenovacion(Date v) { this.fechaRenovacion = v; }
    public String getModeloEquipo() { return modeloEquipo; }
    public void setModeloEquipo(String v) { this.modeloEquipo = v; }
    public Long getCodigoEstadoCelular() { return codigoEstadoCelular; }
    public void setCodigoEstadoCelular(Long v) { this.codigoEstadoCelular = v; }
    public String getDescripcionEstadoCelular() { return descripcionEstadoCelular; }
    public void setDescripcionEstadoCelular(String v) { this.descripcionEstadoCelular = v; }
    public Long getCodigoProveedor() { return codigoProveedor; }
    public void setCodigoProveedor(Long v) { this.codigoProveedor = v; }
    public String getRazonSocialProveedor() { return razonSocialProveedor; }
    public void setRazonSocialProveedor(String v) { this.razonSocialProveedor = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
    public String getUsuarioModificacion() { return usuarioModificacion; }
    public void setUsuarioModificacion(String v) { this.usuarioModificacion = v; }
    public Date getFechaModificacion() { return fechaModificacion; }
    public void setFechaModificacion(Date v) { this.fechaModificacion = v; }
    public Long getUltimoEstadoCelular() { return ultimoEstadoCelular; }
    public void setUltimoEstadoCelular(Long v) { this.ultimoEstadoCelular = v; }
    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }
    public String getDescripcionUltimoEstado() { return descripcionUltimoEstado; }
    public void setDescripcionUltimoEstado(String v) { this.descripcionUltimoEstado = v; }
    public Long getCodigoUltimoEstadoCelular() { return codigoUltimoEstadoCelular; }
    public void setCodigoUltimoEstadoCelular(Long v) { this.codigoUltimoEstadoCelular = v; }
    public Long getCodigoSolicitud() { return codigoSolicitud; }
    public void setCodigoSolicitud(Long v) { this.codigoSolicitud = v; }
}
