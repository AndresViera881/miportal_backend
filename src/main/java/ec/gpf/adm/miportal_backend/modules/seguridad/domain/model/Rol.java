package ec.gpf.adm.miportal_backend.modules.seguridad.domain.model;

/**
 * Domain model: Role assigned to menu options (WF_ROLES).
 */

public class Rol {
    private int    codigo;
    private String descripcion;

    public Rol() {}

    public Rol(int codigo, String descripcion) {
        this.codigo      = codigo;
        this.descripcion = descripcion;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int v) { this.codigo = v; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
}
