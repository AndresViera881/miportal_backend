package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Value object: PK compuesta de WfCelularesItem (codigoItem + codigoCelular + codigoCabecera). */
public class WfCelularesItemPK implements Serializable {
    private long codigoItem;
    private long codigoCelular;
    private long codigoCabecera;

    public WfCelularesItemPK() {}
    public WfCelularesItemPK(long codigoItem, long codigoCelular, long codigoCabecera) {
        this.codigoItem     = codigoItem;
        this.codigoCelular  = codigoCelular;
        this.codigoCabecera = codigoCabecera;
    }
    public long getCodigoItem() { return codigoItem; }
    public void setCodigoItem(long v) { this.codigoItem = v; }
    public long getCodigoCelular() { return codigoCelular; }
    public void setCodigoCelular(long v) { this.codigoCelular = v; }
    public long getCodigoCabecera() { return codigoCabecera; }
    public void setCodigoCabecera(long v) { this.codigoCabecera = v; }
}
