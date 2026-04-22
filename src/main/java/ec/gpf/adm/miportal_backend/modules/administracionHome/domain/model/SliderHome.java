package ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model;

import java.util.Date;

/**
 * Entidad de dominio que representa un Slider del home.
 *
 * Un Slider es un elemento visual tipo carrusel/banner.
 * El campo base64 (presentación) NO existe aquí — vive en el DTO de respuesta.
 */
public class SliderHome {
    private Long codigo;
    private String descripcion;
    private boolean activo;
    private byte[] imagen;

    // Auditoría
    private String usuarioActualizacion;
    private Date fechaActualizacion;

    // -------------------------------------------------------
    // Constructores
    // -------------------------------------------------------

    public SliderHome() {}

    public SliderHome(Long codigo, String descripcion, boolean activo,
                      byte[] imagen, String usuarioActualizacion,
                      Date fechaActualizacion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.activo = activo;
        this.imagen = imagen;
        this.usuarioActualizacion = usuarioActualizacion;
        this.fechaActualizacion = fechaActualizacion;
    }

    // -------------------------------------------------------
    // Comportamiento de negocio
    // -------------------------------------------------------

    /**
     * Verifica si el slider tiene imagen cargada.
     */
    public boolean tieneImagen() {
        return this.imagen != null && this.imagen.length > 0;
    }

    public void activar(String usuarioResponsable) {
        this.activo = true;
        registrarActualizacion(usuarioResponsable);
    }

    public void desactivar(String usuarioResponsable) {
        this.activo = false;
        registrarActualizacion(usuarioResponsable);
    }

    public void registrarActualizacion(String usuario) {
        this.usuarioActualizacion = usuario;
        this.fechaActualizacion = new Date();
    }

    // -------------------------------------------------------
    // Getters y Setters
    // -------------------------------------------------------

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public byte[] getImagen() { return imagen; }
    public void setImagen(byte[] imagen) { this.imagen = imagen; }

    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String u) { this.usuarioActualizacion = u; }

    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date f) { this.fechaActualizacion = f; }
}
