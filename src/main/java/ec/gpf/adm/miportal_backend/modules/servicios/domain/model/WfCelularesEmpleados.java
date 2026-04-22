package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.util.Date;

/** Domain model: WF_CELULARES_EMPLEADOS. PK: numeroCelular (String). */
public class WfCelularesEmpleados {
    private String numeroCelular;
    private Long   codigoPersona;
    private String aceptacion;
    private Date   fechaAceptacion;
    private Date   fechaRenovacion;
    private String modeloEquipo;
    private Long   reporte;
    private Long   codigoEstadoCelular;
    private Long   codigoProveedor;
    private Long   ultimoEstadoCelular;
    private String activo;
    private String usuarioModificacion;
    private Date   fechaModificacion;
    private String comentario;

    public WfCelularesEmpleados() {}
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
    public Long getReporte() { return reporte; }
    public void setReporte(Long v) { this.reporte = v; }
    public Long getCodigoEstadoCelular() { return codigoEstadoCelular; }
    public void setCodigoEstadoCelular(Long v) { this.codigoEstadoCelular = v; }
    public Long getCodigoProveedor() { return codigoProveedor; }
    public void setCodigoProveedor(Long v) { this.codigoProveedor = v; }
    public Long getUltimoEstadoCelular() { return ultimoEstadoCelular; }
    public void setUltimoEstadoCelular(Long v) { this.ultimoEstadoCelular = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
    public String getUsuarioModificacion() { return usuarioModificacion; }
    public void setUsuarioModificacion(String v) { this.usuarioModificacion = v; }
    public Date getFechaModificacion() { return fechaModificacion; }
    public void setFechaModificacion(Date v) { this.fechaModificacion = v; }
    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }
}
