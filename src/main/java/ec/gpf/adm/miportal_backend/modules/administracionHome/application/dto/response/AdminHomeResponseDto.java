package ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response;

import java.util.Date;

/**
 * DTO de respuesta concreto — sale del sistema hacia el cliente.
 * Tiene setters porque el mapper lo construye campo a campo.
 * Incluye base64 que no existe en BD ni en dominio.
 */
public class AdminHomeResponseDto {

    private Long codigo;
    private Long codigoDivision;
    private Long codigoPadre;
    private String tipoContenedor;
    private String nombre;
    private String comentario;
    private boolean activo;
    private String tipoImagenContenedor;
    private String iconoCard;
    private String vistaCard;
    private String tipoContenido;
    private String url;
    private String nombrePdf;
    private String usuarioActualizacion;
    private Date fechaActualizacion;

    // Solo en el DTO — no existen en BD ni en dominio
    private String base64Imagen;
    private String base64Archivo;

    // Getters y setters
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

    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date f) { this.fechaActualizacion = f; }

    public String getBase64Imagen() { return base64Imagen; }
    public void setBase64Imagen(String base64Imagen) { this.base64Imagen = base64Imagen; }

    public String getBase64Archivo() { return base64Archivo; }
    public void setBase64Archivo(String base64Archivo) { this.base64Archivo = base64Archivo; }
}
