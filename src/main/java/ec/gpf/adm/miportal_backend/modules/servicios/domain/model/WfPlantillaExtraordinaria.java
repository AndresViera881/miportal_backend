package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;
import java.util.Date;

/**
 * Domain model: WF_PLANTILLA_EXTRAORDINARIA. PK compuesta (codigoPlantilla + codigoPersona).
 * fechaInicial se setea por @PrePersist en la entidad JPA.
 * identificacion es @Transient — campo auxiliar.
 */
public class WfPlantillaExtraordinaria implements Serializable {
    private WfPlantillaExtraordinariaPK id;
    private Date   fechaInicial;
    private Double cuota;
    private Double monto;
    private int    plazo;
    private Double interes;
    private Long   codigoMotivoPrestamo;
    private String identificacion;  // @Transient en JPA

    public WfPlantillaExtraordinaria() {}
    public WfPlantillaExtraordinariaPK getId() { return id; }
    public void setId(WfPlantillaExtraordinariaPK v) { this.id = v; }
    public Date getFechaInicial() { return fechaInicial; }
    public void setFechaInicial(Date v) { this.fechaInicial = v; }
    public Double getCuota() { return cuota; }
    public void setCuota(Double v) { this.cuota = v; }
    public Double getMonto() { return monto; }
    public void setMonto(Double v) { this.monto = v; }
    public int getPlazo() { return plazo; }
    public void setPlazo(int v) { this.plazo = v; }
    public Double getInteres() { return interes; }
    public void setInteres(Double v) { this.interes = v; }
    public Long getCodigoMotivoPrestamo() { return codigoMotivoPrestamo; }
    public void setCodigoMotivoPrestamo(Long v) { this.codigoMotivoPrestamo = v; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
}
