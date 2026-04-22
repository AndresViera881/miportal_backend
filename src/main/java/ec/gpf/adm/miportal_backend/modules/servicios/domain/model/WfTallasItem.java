package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/**
 * Domain model: WF_TALLAS_ITEM. PK compuesta (codigoItem + codigoTalla).
 * La relación con WfTallas se mantiene en infraestructura.
 */

public class WfTallasItem implements Serializable {
    private WfTallasItemPK id;
    private Double precio;
    private String noDisponible;
    private String codigoJde;

    public WfTallasItem() {}
    public WfTallasItemPK getId() { return id; }
    public void setId(WfTallasItemPK v) { this.id = v; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double v) { this.precio = v; }
    public String getNoDisponible() { return noDisponible; }
    public void setNoDisponible(String v) { this.noDisponible = v; }
    public String getCodigoJde() { return codigoJde; }
    public void setCodigoJde(String v) { this.codigoJde = v; }
}
