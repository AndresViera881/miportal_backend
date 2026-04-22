package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.request;

/**
 * DTO de entrada para guardar o actualizar un documento (WF_DOCUMENTOS).
 *
 * Reemplaza el uso directo de WfDocumento (dominio) como @RequestBody.
 * El dominio no debe ser el contrato HTTP — este DTO actúa como capa
 * de traducción entre lo que envía el cliente y lo que necesita el caso de uso.
 *
 * La decodificación base64 → byte[] ocurre en el DocumentoDtoMapper,
 * no aquí ni en el controller.
 */
public class DocumentoRequest {
    /** Código del proceso al que pertenece este documento. */
    private Long codigoProceso;

    /**
     * Contenido del archivo en Base64 (data URI o Base64 puro).
     * Formato aceptado: "data:application/pdf;base64,JVBERi..." o solo "JVBERi..."
     * El mapper separa por "," y toma el último segmento para decodificar.
     */
    private String base64;

    /** Nombre descriptivo del documento. */
    private String descripcion;

    /** MIME type del archivo: "application/pdf", "image/png", etc. */
    private String mimeType;

    /** Nombre del archivo con extensión, ej: "contrato.pdf". */
    private String fileName;

    /** Usuario que crea/modifica el registro. */
    private String usuarioCreacion;

    /** Tipo de documento según catálogo del sistema. */
    private String tipoDocumento;

    /**
     * A quién va dirigido el documento.
     * Valor "0" significa sin filtro (se convierte a null en el controller).
     */
    private String dirigidoA;

    /** Extensiones permitidas separadas por coma: "pdf,png,jpg". */
    private String extensionesPermitidas;

    /** Comentario u observación adicional. */
    private String comentario;

    /** Estado del documento: "S" = activo, "N" = inactivo. */
    private String activo;

    /** Indica si el documento es obligatorio: "S" o "N". */
    private String obligatorio;

    public DocumentoRequest() {}

    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long codigoProceso) { this.codigoProceso = codigoProceso; }

    public String getBase64() { return base64; }
    public void setBase64(String base64) { this.base64 = base64; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getMimeType() { return mimeType; }
    public void setMimeType(String mimeType) { this.mimeType = mimeType; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String usuarioCreacion) { this.usuarioCreacion = usuarioCreacion; }

    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }

    public String getDirigidoA() { return dirigidoA; }
    public void setDirigidoA(String dirigidoA) { this.dirigidoA = dirigidoA; }

    public String getExtensionesPermitidas() { return extensionesPermitidas; }
    public void setExtensionesPermitidas(String extensionesPermitidas) { this.extensionesPermitidas = extensionesPermitidas; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }

    public String getObligatorio() { return obligatorio; }
    public void setObligatorio(String obligatorio) { this.obligatorio = obligatorio; }
}
