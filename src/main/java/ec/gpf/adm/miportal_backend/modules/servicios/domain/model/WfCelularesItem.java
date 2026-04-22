package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/**
 * Domain model: WF_CELULARES_ITEM. PK compuesta (codigoItem + codigoCelular + codigoCabecera).
 * Las relaciones con WfItems, WfCelulares y WfCabeceraCelulares se mantienen en infraestructura.
 */

public class WfCelularesItem implements Serializable {
    private WfCelularesItemPK id;
    private Double precio;
    private String noDisponible;

    public WfCelularesItem() {}
    public WfCelularesItemPK getId() { return id; }
    public void setId(WfCelularesItemPK v) { this.id = v; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double v) { this.precio = v; }
    public String getNoDisponible() { return noDisponible; }
    public void setNoDisponible(String v) { this.noDisponible = v; }
}
