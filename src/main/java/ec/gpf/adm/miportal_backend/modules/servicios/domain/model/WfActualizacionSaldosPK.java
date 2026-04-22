package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Value object: PK compuesta de WfActualizacionSaldos (codigo:String + linea:long). */
public class WfActualizacionSaldosPK implements Serializable {
    private String codigo;
    private long   linea;

    public WfActualizacionSaldosPK() {}
    public WfActualizacionSaldosPK(String codigo, long linea) {
        this.codigo = codigo;
        this.linea  = linea;
    }
    public String getCodigo() { return codigo; }
    public void setCodigo(String v) { this.codigo = v; }
    public long getLinea() { return linea; }
    public void setLinea(long v) { this.linea = v; }
}
