package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.response;

import java.util.Date;

/**
 * DTO de salida para el endpoint de búsqueda por filtros (porFiltrosBusquedaPaginada).
 *
 * Refleja todos los campos del JOIN enriquecido de buscarDocumentosPorFiltros.
 * Incluye base64 generado desde el contenido binario.
 * A diferencia de DocumentoResponseDto, incluye campos de solicitud/validación.
 */

public class DocumentoArchivoResponseDto {
    private String archivoEmergente;
    private Long   codigo;
    private Long   codigoProceso;
    private Long   codigoDocumento;
    private Long   codigoSolicitudColaborador;
    private String descripcion;
    private String comentario;
    private String dirigidoA;
    private String descripcionDocumento;
    private Date   fechaCreacion;
    private String fileName;
    private String fullFileName;
    private String mimeType;
    private String tipoDocumento;
    private String nombreUsuario;
    private String usuarioCreacion;
    private String extensionesPermitidas;
    private String validacionSolicitud;
    private String usuarioValidacion;
    private String activo;
    private String obligatorio;

    /**
     * Contenido convertido a Base64 para consumo directo en frontend.
     * Null si el registro no tiene contenido binario.
     */
    private String base64;

    public DocumentoArchivoResponseDto() {}

    public String getArchivoEmergente() { return archivoEmergente; }
    public void setArchivoEmergente(String v) { this.archivoEmergente = v; }

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long v) { this.codigoProceso = v; }

    public Long getCodigoDocumento() { return codigoDocumento; }
    public void setCodigoDocumento(Long v) { this.codigoDocumento = v; }

    public Long getCodigoSolicitudColaborador() { return codigoSolicitudColaborador; }
    public void setCodigoSolicitudColaborador(Long v) { this.codigoSolicitudColaborador = v; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }

    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }

    public String getDirigidoA() { return dirigidoA; }
    public void setDirigidoA(String v) { this.dirigidoA = v; }

    public String getDescripcionDocumento() { return descripcionDocumento; }
    public void setDescripcionDocumento(String v) { this.descripcionDocumento = v; }

    public Date getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Date v) { this.fechaCreacion = v; }

    public String getFileName() { return fileName; }
    public void setFileName(String v) { this.fileName = v; }

    public String getFullFileName() { return fullFileName; }
    public void setFullFileName(String v) { this.fullFileName = v; }

    public String getMimeType() { return mimeType; }
    public void setMimeType(String v) { this.mimeType = v; }

    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String v) { this.tipoDocumento = v; }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String v) { this.usuarioCreacion = v; }

    public String getExtensionesPermitidas() { return extensionesPermitidas; }
    public void setExtensionesPermitidas(String v) { this.extensionesPermitidas = v; }

    public String getValidacionSolicitud() { return validacionSolicitud; }
    public void setValidacionSolicitud(String v) { this.validacionSolicitud = v; }

    public String getUsuarioValidacion() { return usuarioValidacion; }
    public void setUsuarioValidacion(String v) { this.usuarioValidacion = v; }

    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }

    public String getObligatorio() { return obligatorio; }
    public void setObligatorio(String v) { this.obligatorio = v; }

    public String getBase64() { return base64; }
    public void setBase64(String v) { this.base64 = v; }
}
