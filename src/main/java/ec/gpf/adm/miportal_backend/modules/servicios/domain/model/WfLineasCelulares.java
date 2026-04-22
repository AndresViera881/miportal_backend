package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

/** Domain model: WF_LINEAS_CELULARES. PK: codigo (long, sequence WF_LCR_SEQ). */
public class WfLineasCelulares {
    private long   codigo;
    private int    numeroLineas;
    private Double valorDesde;
    private Double valorHasta;

    public WfLineasCelulares() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public int getNumeroLineas() { return numeroLineas; }
    public void setNumeroLineas(int v) { this.numeroLineas = v; }
    public Double getValorDesde() { return valorDesde; }
    public void setValorDesde(Double v) { this.valorDesde = v; }
    public Double getValorHasta() { return valorHasta; }
    public void setValorHasta(Double v) { this.valorHasta = v; }
}
