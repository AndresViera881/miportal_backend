package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;
import java.util.Date;

/** Domain model: WF_TABLAS_AMORTIZACION. PK compuesta (codigoSolicitudColaborador + numeroCuota). */
public class WfTablasAmortizacion implements Serializable {
    private WfTablasAmortizacionPK id;
    private Double alicuota;
    private Double amortizacion;
    private Double capital;
    private Date fechaCuota;
    private Double interes;
    private Double porcentajeMensual;
    private Double valorActual;

    public WfTablasAmortizacion() {}
    public WfTablasAmortizacionPK getId() { return id; }
    public void setId(WfTablasAmortizacionPK v) { this.id = v; }
    public Double getAlicuota() { return alicuota; }
    public void setAlicuota(Double v) { this.alicuota = v; }
    public Double getAmortizacion() { return amortizacion; }
    public void setAmortizacion(Double v) { this.amortizacion = v; }
    public Double getCapital() { return capital; }
    public void setCapital(Double v) { this.capital = v; }
    public Date getFechaCuota() { return fechaCuota; }
    public void setFechaCuota(Date v) { this.fechaCuota = v; }
    public Double getInteres() { return interes; }
    public void setInteres(Double v) { this.interes = v; }
    public Double getPorcentajeMensual() { return porcentajeMensual; }
    public void setPorcentajeMensual(Double v) { this.porcentajeMensual = v; }
    public Double getValorActual() { return valorActual; }
    public void setValorActual(Double v) { this.valorActual = v; }
}
