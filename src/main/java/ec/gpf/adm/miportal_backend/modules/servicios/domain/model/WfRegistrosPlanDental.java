package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.util.Date;

/** Domain model: WF_REGISTROS_PLAN_DENTAL. PK: codigoPersona (Long). */
public class WfRegistrosPlanDental {
    private Long   codigoPersona;
    private Long   codigoTipoPlan;
    private Date fechaInicio;
    private Date   fechaFin;
    private Date   fechaActualizacion;
    private Double valorActual;
    private String estado;

    public WfRegistrosPlanDental() {}
    public Long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(Long v) { this.codigoPersona = v; }
    public Long getCodigoTipoPlan() { return codigoTipoPlan; }
    public void setCodigoTipoPlan(Long v) { this.codigoTipoPlan = v; }
    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date v) { this.fechaInicio = v; }
    public Date getFechaFin() { return fechaFin; }
    public void setFechaFin(Date v) { this.fechaFin = v; }
    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date v) { this.fechaActualizacion = v; }
    public Double getValorActual() { return valorActual; }
    public void setValorActual(Double v) { this.valorActual = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
}
