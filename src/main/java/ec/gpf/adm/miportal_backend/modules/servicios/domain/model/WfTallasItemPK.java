package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Value object: PK compuesta de WfTallasItem (codigoItem + codigoTalla). */
public class WfTallasItemPK implements Serializable {
    private long codigoItem;
    private long codigoTalla;

    public WfTallasItemPK() {}
    public WfTallasItemPK(long codigoItem, long codigoTalla) {
        this.codigoItem  = codigoItem;
        this.codigoTalla = codigoTalla;
    }
    public long getCodigoItem() { return codigoItem; }
    public void setCodigoItem(long v) { this.codigoItem = v; }
    public long getCodigoTalla() { return codigoTalla; }
    public void setCodigoTalla(long v) { this.codigoTalla = v; }
}
