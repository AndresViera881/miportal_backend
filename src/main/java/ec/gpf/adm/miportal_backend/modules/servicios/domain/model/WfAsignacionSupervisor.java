package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;
import java.util.Date;

/** Domain model: WF_ASIGNACION_SUPERVISOR. PK: codigo (Long, sequence WF_ATS_SEQ). */
public class WfAsignacionSupervisor implements Serializable {
    private Long   codigo;
    private String supervisorActual;
    private String supervisorTemporal;
    private String motivo;
    private String activo;
    private Date fechaAsignacion;
    private Date   fechaFinalizacion;
    private String asignador;

    public WfAsignacionSupervisor() {}
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public String getSupervisorActual() { return supervisorActual; }
    public void setSupervisorActual(String v) { this.supervisorActual = v; }
    public String getSupervisorTemporal() { return supervisorTemporal; }
    public void setSupervisorTemporal(String v) { this.supervisorTemporal = v; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String v) { this.motivo = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
    public Date getFechaAsignacion() { return fechaAsignacion; }
    public void setFechaAsignacion(Date v) { this.fechaAsignacion = v; }
    public Date getFechaFinalizacion() { return fechaFinalizacion; }
    public void setFechaFinalizacion(Date v) { this.fechaFinalizacion = v; }
    public String getAsignador() { return asignador; }
    public void setAsignador(String v) { this.asignador = v; }
}
