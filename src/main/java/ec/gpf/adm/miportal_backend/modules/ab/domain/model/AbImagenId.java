package ec.gpf.adm.miportal_backend.modules.ab.domain.model;

import java.io.Serializable;

/**
 * Value object: clave compuesta de Imagen (AB_IMAGENES).
 * Equivale a AbImagenesPK en la capa de infraestructura.
 * Se mantiene en dominio porque es parte natural de la identidad de Imagen.
 */
public class AbImagenId implements Serializable {
    private long persona;  // FK → AB_PERSONAS.CODIGO
    private long codigo;

    public AbImagenId() {}

    public AbImagenId(long persona, long codigo) {
        this.persona = persona;
        this.codigo  = codigo;
    }

    public long getPersona() { return persona; }
    public void setPersona(long v) { this.persona = v; }

    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
}
