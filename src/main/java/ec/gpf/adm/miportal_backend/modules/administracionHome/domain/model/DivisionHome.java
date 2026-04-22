package ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model;

import java.util.Date;

/**
 * Entidad de dominio que representa una División del home.
 *
 * Una División actúa como agrupador/contenedor de elementos AdminHome.
 * Relación: DivisionHome (1) ──► (N) AdminHome
 *
 * Sin anotaciones JPA, sin dependencias de frameworks.
 */
public class DivisionHome {
    private Long codigo;
    private String nombre;
    private String comentario;
    private boolean activo;

    // Auditoría
    private String usuarioActualizacion;
    private Date fechaActualizacion;

    // -------------------------------------------------------
    // Constructores
    // -------------------------------------------------------

    public DivisionHome() {}

    public DivisionHome(Long codigo, String nombre, String comentario,
                        boolean activo, String usuarioActualizacion,
                        Date fechaActualizacion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.comentario = comentario;
        this.activo = activo;
        this.usuarioActualizacion = usuarioActualizacion;
        this.fechaActualizacion = fechaActualizacion;
    }

    // -------------------------------------------------------
    // Comportamiento de negocio
    // -------------------------------------------------------

    /**
     * Activa la división y registra auditoría.
     * Una división activa permite que sus AdminHome sean visibles.
     */
    public void activar(String usuarioResponsable) {
        this.activo = true;
        registrarActualizacion(usuarioResponsable);
    }

    /**
     * Desactiva la división.
     * Semánticamente implica que todos sus AdminHome quedan ocultos,
     * aunque esa regla se puede reforzar en el caso de uso.
     */
    public void desactivar(String usuarioResponsable) {
        this.activo = false;
        registrarActualizacion(usuarioResponsable);
    }

    /**
     * Registra auditoría de la última modificación.
     * Reemplaza el @PrePersist de JPA sin acoplarse a él.
     */
    public void registrarActualizacion(String usuario) {
        this.usuarioActualizacion = usuario;
        this.fechaActualizacion = new Date();
    }

    /**
     * Valida que la división tenga los datos mínimos requeridos.
     * Las validaciones de negocio viven en el dominio, no en el servicio.
     */
    public boolean esValida() {
        return this.nombre != null && !this.nombre.isBlank();
    }

    // -------------------------------------------------------
    // Getters y Setters
    // -------------------------------------------------------

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String u) { this.usuarioActualizacion = u; }

    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date f) { this.fechaActualizacion = f; }
}
