package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

/** Domain model: WF_RANGO_PERMITIDOS_RIFA. PK: codigo (long, sin sequence). */
public class WfRangosPermitidosRifa {
    private long   codigo;
    private int    cantidadBoletos;
    private Double valorDesde;
    private Double valorHasta;

    public WfRangosPermitidosRifa() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public int getCantidadBoletos() { return cantidadBoletos; }
    public void setCantidadBoletos(int v) { this.cantidadBoletos = v; }
    public Double getValorDesde() { return valorDesde; }
    public void setValorDesde(Double v) { this.valorDesde = v; }
    public Double getValorHasta() { return valorHasta; }
    public void setValorHasta(Double v) { this.valorHasta = v; }
}
