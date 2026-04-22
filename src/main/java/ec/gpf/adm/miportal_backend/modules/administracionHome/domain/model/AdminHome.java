package ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model;

import java.util.Date;

/**
 * Entidad de dominio que representa un elemento del panel de administración home.
 *
 * IMPORTANTE: Esta clase NO tiene dependencias de frameworks (JPA, Spring, etc.).
 * Es POJO puro. El dominio es el núcleo de la aplicación y debe ser
 * completamente independiente de la infraestructura.
 */
public class AdminHome {
    private Long codigo;
    private Long codigoDivision;
    private Long codigoPadre;
    private String tipoContenedor;
    private String nombre;
    private String comentario;
    private boolean activo;

    // Contenido visual
    private String tipoImagenContenedor;
    private String iconoCard;
    private byte[] imagenCard;
    private String vistaCard;

    // Contenido vinculado
    private String tipoContenido;
    private String url;
    private String nombrePdf;
    private byte[] archivoPdf;

    // Auditoría
    private String usuarioActualizacion;
    private Date fechaActualizacion;

    // -------------------------------------------------------
    // Constructores
    // -------------------------------------------------------

    public AdminHome() {}

    // Constructor completo esto es útil en el mapper de infraestructura
    public AdminHome(Long codigo, Long codigoDivision, Long codigoPadre,
                     String tipoContenedor, String nombre, String comentario,
                     boolean activo, String tipoImagenContenedor, String iconoCard,
                     byte[] imagenCard, String vistaCard, String tipoContenido,
                     String url, String nombrePdf, byte[] archivoPdf,
                     String usuarioActualizacion, Date fechaActualizacion) {
        this.codigo = codigo;
        this.codigoDivision = codigoDivision;
        this.codigoPadre = codigoPadre;
        this.tipoContenedor = tipoContenedor;
        this.nombre = nombre;
        this.comentario = comentario;
        this.activo = activo;
        this.tipoImagenContenedor = tipoImagenContenedor;
        this.iconoCard = iconoCard;
        this.imagenCard = imagenCard;
        this.vistaCard = vistaCard;
        this.tipoContenido = tipoContenido;
        this.url = url;
        this.nombrePdf = nombrePdf;
        this.archivoPdf = archivoPdf;
        this.usuarioActualizacion = usuarioActualizacion;
        this.fechaActualizacion = fechaActualizacion;
    }

    // -------------------------------------------------------
    // Comportamiento de negocio (aquí va la lógica, no en servicios)
    // -------------------------------------------------------

    /**
     * Verifica si este elemento tiene contenido de tipo enlace externo.
     * La lógica de negocio pertenece a la entidad, no al servicio.
     */
    public boolean esContenidoUrl() {
        return "URL".equalsIgnoreCase(this.tipoContenido) && this.url != null && !this.url.isBlank();
    }

    /**
     * Verifica si este elemento tiene un PDF asociado.
     */
    public boolean tieneArchivoPdf() {
        return this.archivoPdf != null && this.archivoPdf.length > 0;
    }

    /**
     * Verifica si este elemento tiene imagen de card.
     */
    public boolean tieneImagenCard() {
        return this.imagenCard != null && this.imagenCard.length > 0;
    }

    /**
     * Activa el elemento y registra el usuario que realizó el cambio.
     */
    public void activar(String usuarioResponsable) {
        this.activo = true;
        this.usuarioActualizacion = usuarioResponsable;
        this.fechaActualizacion = new Date();
    }

    /**
     * Desactiva el elemento.
     */
    public void desactivar(String usuarioResponsable) {
        this.activo = false;
        this.usuarioActualizacion = usuarioResponsable;
        this.fechaActualizacion = new Date();
    }

    /**
     * Marca la fecha de actualización al momento de persistir.
     * Equivalente al @PrePersist, pero sin dependencia de JPA.
     */
    public void registrarActualizacion(String usuario) {
        this.usuarioActualizacion = usuario;
        this.fechaActualizacion = new Date();
    }

    // -------------------------------------------------------
    // Getters y Setters
    // -------------------------------------------------------

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public Long getCodigoDivision() { return codigoDivision; }
    public void setCodigoDivision(Long codigoDivision) { this.codigoDivision = codigoDivision; }

    public Long getCodigoPadre() { return codigoPadre; }
    public void setCodigoPadre(Long codigoPadre) { this.codigoPadre = codigoPadre; }

    public String getTipoContenedor() { return tipoContenedor; }
    public void setTipoContenedor(String tipoContenedor) { this.tipoContenedor = tipoContenedor; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public String getTipoImagenContenedor() { return tipoImagenContenedor; }
    public void setTipoImagenContenedor(String tipoImagenContenedor) { this.tipoImagenContenedor = tipoImagenContenedor; }

    public String getIconoCard() { return iconoCard; }
    public void setIconoCard(String iconoCard) { this.iconoCard = iconoCard; }

    public byte[] getImagenCard() { return imagenCard; }
    public void setImagenCard(byte[] imagenCard) { this.imagenCard = imagenCard; }

    public String getVistaCard() { return vistaCard; }
    public void setVistaCard(String vistaCard) { this.vistaCard = vistaCard; }

    public String getTipoContenido() { return tipoContenido; }
    public void setTipoContenido(String tipoContenido) { this.tipoContenido = tipoContenido; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getNombrePdf() { return nombrePdf; }
    public void setNombrePdf(String nombrePdf) { this.nombrePdf = nombrePdf; }

    public byte[] getArchivoPdf() { return archivoPdf; }
    public void setArchivoPdf(byte[] archivoPdf) { this.archivoPdf = archivoPdf; }

    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String usuarioActualizacion) { this.usuarioActualizacion = usuarioActualizacion; }

    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }
}
