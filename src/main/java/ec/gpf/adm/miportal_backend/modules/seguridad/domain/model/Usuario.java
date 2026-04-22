package ec.gpf.adm.miportal_backend.modules.seguridad.domain.model;


import java.util.Date;

/**
 * Domain model: User of the portal.
 * Pure POJO — no JPA, no Spring annotations.
 * Combines WF_USUARIOS + AB_PERSONAS (join resolved at infra level).
 */

public class Usuario {

    private String nombreUsuario;   // PK — WF_USUARIOS.NOMBRE_USUARIO
    private long   codigoPersona;   // FK → AB_PERSONAS.CODIGO
    private Date   fechaCreacion;
    private String activo;
    private String email;

    // Denormalized from AbPersonaEntity
    private String identificacion;
    private String primerApellido;
    private String segundoApellido;
    private String primerNombre;
    private String segundoNombre;

    public Usuario() {}

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }

    public long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(long v) { this.codigoPersona = v; }

    public Date getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Date v) { this.fechaCreacion = v; }

    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }

    public String getEmail() { return email; }
    public void setEmail(String v) { this.email = v; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }

    public String getPrimerApellido() { return primerApellido; }
    public void setPrimerApellido(String v) { this.primerApellido = v; }

    public String getSegundoApellido() { return segundoApellido; }
    public void setSegundoApellido(String v) { this.segundoApellido = v; }

    public String getPrimerNombre() { return primerNombre; }
    public void setPrimerNombre(String v) { this.primerNombre = v; }

    public String getSegundoNombre() { return segundoNombre; }
    public void setSegundoNombre(String v) { this.segundoNombre = v; }
}
