package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Value object: PK compuesta de WfMovimientosFideicomiso (codigoPersona + codigo). */
public class WfMovimientosFideicomisoPK implements Serializable {
    private long codigoPersona;
    private long codigo;

    public WfMovimientosFideicomisoPK() {}
    public WfMovimientosFideicomisoPK(long codigoPersona, long codigo) {
        this.codigoPersona = codigoPersona;
        this.codigo        = codigo;
    }
    public long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(long v) { this.codigoPersona = v; }
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
}
