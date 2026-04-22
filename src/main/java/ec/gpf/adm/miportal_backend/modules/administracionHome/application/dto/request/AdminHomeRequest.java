package ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request;

/**
 * DTO de entrada para crear/actualizar AdminHome.
 * Recibe base64 del frontend — la decodificación a byte[] ocurre en el Service.
 */
public class AdminHomeRequest {
    private Long codigoDivision;
    private Long codigoPadre;
    private String tipoContenedor;
    private String nombre;
    private String comentario;
    private String activo;
    private String tipoImagenContenedor;
    private String iconoCard;
    private String vistaCard;
    private String tipoContenido;
    private String url;
    private String nombrePdf;
    private String usuarioActualizacion;

    // Base64 viene del frontend — se decodifica en el Service
    private String base64Imagen;
    private String base64Archivo;

    // Getters y setters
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

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }

    public String getTipoImagenContenedor() { return tipoImagenContenedor; }
    public void setTipoImagenContenedor(String v) { this.tipoImagenContenedor = v; }

    public String getIconoCard() { return iconoCard; }
    public void setIconoCard(String iconoCard) { this.iconoCard = iconoCard; }

    public String getVistaCard() { return vistaCard; }
    public void setVistaCard(String vistaCard) { this.vistaCard = vistaCard; }

    public String getTipoContenido() { return tipoContenido; }
    public void setTipoContenido(String tipoContenido) { this.tipoContenido = tipoContenido; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getNombrePdf() { return nombrePdf; }
    public void setNombrePdf(String nombrePdf) { this.nombrePdf = nombrePdf; }

    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String u) { this.usuarioActualizacion = u; }

    public String getBase64Imagen() { return base64Imagen; }
    public void setBase64Imagen(String base64Imagen) { this.base64Imagen = base64Imagen; }

    public String getBase64Archivo() { return base64Archivo; }
    public void setBase64Archivo(String base64Archivo) { this.base64Archivo = base64Archivo; }
}
