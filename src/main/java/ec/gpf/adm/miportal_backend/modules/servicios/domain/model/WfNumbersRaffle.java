package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.util.Date;

/**
 * Domain model: WF_NUMBERS_RAFFLE. PK: codigo (Long, sequence WF_RFN_SEQ).
 * fechaIngreso se setea por @PrePersist en la entidad JPA.
 */

public class WfNumbersRaffle {
    private Long   codigo;
    private Long   codigoPersona;
    private Long   codigoSolicitud;
    private String estado;
    private String usuarioIngreso;
    private String usuarioActualizacion;
    private Date   fechaIngreso;
    private Date fechaActualizacion;

    public WfNumbersRaffle() {}
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public Long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(Long v) { this.codigoPersona = v; }
    public Long getCodigoSolicitud() { return codigoSolicitud; }
    public void setCodigoSolicitud(Long v) { this.codigoSolicitud = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public String getUsuarioIngreso() { return usuarioIngreso; }
    public void setUsuarioIngreso(String v) { this.usuarioIngreso = v; }
    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String v) { this.usuarioActualizacion = v; }
    public Date getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(Date v) { this.fechaIngreso = v; }
    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date v) { this.fechaActualizacion = v; }
}
