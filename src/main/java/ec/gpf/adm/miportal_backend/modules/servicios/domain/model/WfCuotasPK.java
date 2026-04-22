package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Value object: PK compuesta de WfCuotas (codigoProceso + codigo). */
public class WfCuotasPK implements Serializable {

    private long codigoProceso;
    private long codigo;

    public WfCuotasPK() {}
    public WfCuotasPK(long codigoProceso, long codigo) {
        this.codigoProceso = codigoProceso;
        this.codigo        = codigo;
    }
    public long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(long v) { this.codigoProceso = v; }
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
}
