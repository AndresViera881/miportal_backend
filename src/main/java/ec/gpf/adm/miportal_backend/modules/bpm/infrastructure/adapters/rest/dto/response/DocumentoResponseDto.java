package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.response;

import java.util.Date;

/**
 * DTO de salida para un documento individual (guardar, actualizar, buscarPorId).
 * Reemplaza la exposición directa del dominio WfDocumento como respuesta HTTP.
 * Incluye base64 para el frontend (generado desde byte[] contenido por el mapper).
 * El campo contenido (byte[]) NO se expone — el frontend consume base64.
 */
public class DocumentoResponseDto {
    private Long   codigo;
    private Long   codigoProceso;
    private String descripcion;
    private String mimeType;
    private String fileName;
    private Date   fechaCreacion;
    private String usuarioCreacion;
    private String tipoDocumento;
    private String dirigidoA;
    private String extensionesPermitidas;
    private String comentario;
    private String activo;
    private String obligatorio;

    /**
     * Contenido del archivo en Base64.
     * Generado por el mapper a partir de byte[] contenido del dominio.
     * Es null si el documento fue listado sin contenido (listarSinContenido).
     */
    private String base64;

    public DocumentoResponseDto() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long codigoProceso) { this.codigoProceso = codigoProceso; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getMimeType() { return mimeType; }
    public void setMimeType(String mimeType) { this.mimeType = mimeType; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public Date getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Date fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String usuarioCreacion) { this.usuarioCreacion = usuarioCreacion; }

    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }

    public String getDirigidoA() { return dirigidoA; }
    public void setDirigidoA(String dirigidoA) { this.dirigidoA = dirigidoA; }

    public String getExtensionesPermitidas() { return extensionesPermitidas; }
    public void setExtensionesPermitidas(String ext) { this.extensionesPermitidas = ext; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }

    public String getObligatorio() { return obligatorio; }
    public void setObligatorio(String obligatorio) { this.obligatorio = obligatorio; }

    public String getBase64() { return base64; }
    public void setBase64(String base64) { this.base64 = base64; }
}
