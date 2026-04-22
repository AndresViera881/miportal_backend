package ec.gpf.adm.miportal_backend.modules.ab.domain.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * Domain model: imagen vinculada a una persona (AB_IMAGENES).
 * PK compuesta: (persona, codigo).
 * base64 es un campo transient de presentación — no se persiste.
 */

public class AbImagen implements Serializable {
    private static final long serialVersionUID = 1L;

    private AbImagenId id;
    private byte[]     imagen;
    private Long       tipoImagen;
    private Date       fechaCreacion;
    private String     usuarioCreacion;
    private Date       fechaActualizacion;
    private String     usuarioActualizacion;
    private Long       personaAdicional;
    private String     base64; // transient — solo para recibir desde el frontend

    public AbImagen() {}

    // Constructor completo — antes declarado incorrectamente como void
    public AbImagen(AbImagenId id,
                    byte[] imagen,
                    Long tipoImagen,
                    Date fechaCreacion,
                    String usuarioCreacion,
                    Date fechaActualizacion,
                    String usuarioActualizacion,
                    Long personaAdicional) {
        this.id                  = id;
        this.imagen              = imagen;
        this.tipoImagen          = tipoImagen;
        this.fechaCreacion       = fechaCreacion;
        this.usuarioCreacion     = usuarioCreacion;
        this.fechaActualizacion  = fechaActualizacion;
        this.usuarioActualizacion = usuarioActualizacion;
        this.personaAdicional    = personaAdicional;
    }

    public AbImagenId getId()              { return id; }
    public void setId(AbImagenId v)        { this.id = v; }

    public byte[] getImagen()              { return imagen; }
    public void setImagen(byte[] v)        { this.imagen = v; }

    public Long getTipoImagen()            { return tipoImagen; }   // Long, no long
    public void setTipoImagen(Long v)      { this.tipoImagen = v; }

    public Date getFechaCreacion()         { return fechaCreacion; }
    public void setFechaCreacion(Date v)   { this.fechaCreacion = v; }

    public String getUsuarioCreacion()             { return usuarioCreacion; }
    public void setUsuarioCreacion(String v)       { this.usuarioCreacion = v; }

    public Date getFechaActualizacion()            { return fechaActualizacion; }
    public void setFechaActualizacion(Date v)      { this.fechaActualizacion = v; }

    public String getUsuarioActualizacion()        { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String v)  { this.usuarioActualizacion = v; }

    public Long getPersonaAdicional()              { return personaAdicional; }
    public void setPersonaAdicional(Long v)        { this.personaAdicional = v; }

    public String getBase64()              { return base64; }
    public void setBase64(String v)        { this.base64 = v; }
}
