package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Domain model: WF_CUOTAS. PK compuesta: (codigoProceso, codigo). */
public class WfCuotas implements Serializable {

    private WfCuotasPK id;
    private int    numeroCuotas;
    private double valorDesde;
    private double valorHasta;

    public WfCuotas() {}
    public WfCuotasPK getId() { return id; }
    public void setId(WfCuotasPK v) { this.id = v; }
    public int getNumeroCuotas() { return numeroCuotas; }
    public void setNumeroCuotas(int v) { this.numeroCuotas = v; }
    public double getValorDesde() { return valorDesde; }
    public void setValorDesde(double v) { this.valorDesde = v; }
    public double getValorHasta() { return valorHasta; }
    public void setValorHasta(double v) { this.valorHasta = v; }
}
