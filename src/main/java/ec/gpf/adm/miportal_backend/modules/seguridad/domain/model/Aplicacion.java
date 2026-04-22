package ec.gpf.adm.miportal_backend.modules.seguridad.domain.model;


import java.util.List;

/**
 * Domain model: Registered application in the portal (WF_APLICACIONES).
 * menus es @Transient en la entidad — se puebla por separado en el servicio.
 */

public class Aplicacion {
    private String          codigo;       // PK length=3
    private String          descripcion;
    private String          ejecutable;   // flag '1'/'0'
    private String          url;
    private String          sistema;
    private List<OpcionMenu> menus;

    public Aplicacion() {}

    public String getCodigo() { return codigo; }
    public void setCodigo(String v) { this.codigo = v; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }

    public String getEjecutable() { return ejecutable; }
    public void setEjecutable(String v) { this.ejecutable = v; }

    public String getUrl() { return url; }
    public void setUrl(String v) { this.url = v; }

    public String getSistema() { return sistema; }
    public void setSistema(String v) { this.sistema = v; }

    public List<OpcionMenu> getMenus() { return menus; }
    public void setMenus(List<OpcionMenu> v) { this.menus = v; }
}
