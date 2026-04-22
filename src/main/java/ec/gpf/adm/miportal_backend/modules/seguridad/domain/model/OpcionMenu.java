package ec.gpf.adm.miportal_backend.modules.seguridad.domain.model;


import java.util.List;

/**
 * Domain model: Menu option visible to users by role (WF_OPCIONES_MENU).
 * Auto-referencial via codigoPadre; se resuelve como lista plana
 * a través de la native query en infraestructura.
 */

public class OpcionMenu {

    private String          codigo;
    private String          codigoPadre;
    private String          codigoAplicacion;
    private String          descripcion;
    private String          ejecutable;
    private String          url;
    private int             orden;
    private List<Rol>        roles;
    private List<OpcionMenu> opcionesHijo;

    public OpcionMenu() {}

    public String getCodigo() { return codigo; }
    public void setCodigo(String v) { this.codigo = v; }

    public String getCodigoPadre() { return codigoPadre; }
    public void setCodigoPadre(String v) { this.codigoPadre = v; }

    public String getCodigoAplicacion() { return codigoAplicacion; }
    public void setCodigoAplicacion(String v) { this.codigoAplicacion = v; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }

    public String getEjecutable() { return ejecutable; }
    public void setEjecutable(String v) { this.ejecutable = v; }

    public String getUrl() { return url; }
    public void setUrl(String v) { this.url = v; }

    public int getOrden() { return orden; }
    public void setOrden(int v) { this.orden = v; }

    public List<Rol> getRoles() { return roles; }
    public void setRoles(List<Rol> v) { this.roles = v; }

    public List<OpcionMenu> getOpcionesHijo() { return opcionesHijo; }
    public void setOpcionesHijo(List<OpcionMenu> v) { this.opcionesHijo = v; }
}
