package ec.gpf.adm.miportal_backend.modules.ab.domain.model;


import java.io.Serializable;

/**
 * Domain model: catálogo de tipos de imagen.
 * No tiene nombre de tabla explícito en el original (@Entity sin @Table).
 */

public class AbTipoImagen implements Serializable {

    private long   codigo;
    private String descripcion;

    public AbTipoImagen() {}

    public AbTipoImagen(long codigo, String descripcion) {
        this.codigo      = codigo;
        this.descripcion = descripcion;
    }

    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
}
