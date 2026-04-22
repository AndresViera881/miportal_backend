package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Domain model: WF_TABLAS_PRESTAMOS. PK: codigo (long, sequence WF_TPO_SEQ). */
public class WfTablaPrestamos implements Serializable {
    private long   codigo;
    private double mesesTrabajoDesde;
    private double mesesTrabajoHasta;
    private double montoMaximo;
    private String tipo;

    public WfTablaPrestamos() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public double getMesesTrabajoDesde() { return mesesTrabajoDesde; }
    public void setMesesTrabajoDesde(double v) { this.mesesTrabajoDesde = v; }
    public double getMesesTrabajoHasta() { return mesesTrabajoHasta; }
    public void setMesesTrabajoHasta(double v) { this.mesesTrabajoHasta = v; }
    public double getMontoMaximo() { return montoMaximo; }
    public void setMontoMaximo(double v) { this.montoMaximo = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
}
