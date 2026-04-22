package ec.gpf.adm.miportal_backend.modules.bpm.domain.model;

import java.util.Date;

/**
 * Domain model: documento almacenado por proceso (WF_DOCUMENTOS).
 * PK generada por Oracle sequence WF_DOC_SEQ.
 * base64 es @Transient — solo para recibir/enviar contenido desde el frontend.
 */

public class WfDocumento {
    private long   codigo;
    private Long   codigoProceso;
    private byte[] contenido;       // @Lob — puede ser null en listados sin contenido
    private String descripcion;
    private String mimeType;
    private String fileName;
    private Date   fechaCreacion;   // seteada por @PrePersist en la entidad
    private String usuarioCreacion;
    private String tipoDocumento;
    private String dirigidoA;
    private String extensionesPermitidas;
    private String comentario;
    private String activo;
    private String obligatorio;
    private String base64;          // transient — para recibir desde frontend y generar documento

    public WfDocumento() {}

    public WfDocumento(long codigo, Long codigoProceso, byte[] contenido, String descripcion, String mimeType, String fileName, Date fechaCreacion, String usuarioCreacion, String tipoDocumento, String dirigidoA, String extensionesPermitidas, String comentario, String activo, String obligatorio, String base64) {
        this.codigo = codigo;
        this.codigoProceso = codigoProceso;
        this.contenido = contenido;
        this.descripcion = descripcion;
        this.mimeType = mimeType;
        this.fileName = fileName;
        this.fechaCreacion = fechaCreacion;
        this.usuarioCreacion = usuarioCreacion;
        this.tipoDocumento = tipoDocumento;
        this.dirigidoA = dirigidoA;
        this.extensionesPermitidas = extensionesPermitidas;
        this.comentario = comentario;
        this.activo = activo;
        this.obligatorio = obligatorio;
        this.base64 = base64;
    }

    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }

    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long v) { this.codigoProceso = v; }

    public byte[] getContenido() { return contenido; }
    public void setContenido(byte[] v) { this.contenido = v; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }

    public String getMimeType() { return mimeType; }
    public void setMimeType(String v) { this.mimeType = v; }

    public String getFileName() { return fileName; }
    public void setFileName(String v) { this.fileName = v; }

    public Date getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Date v) { this.fechaCreacion = v; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String v) { this.usuarioCreacion = v; }

    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String v) { this.tipoDocumento = v; }

    public String getDirigidoA() { return dirigidoA; }
    public void setDirigidoA(String v) { this.dirigidoA = v; }

    public String getExtensionesPermitidas() { return extensionesPermitidas; }
    public void setExtensionesPermitidas(String v) { this.extensionesPermitidas = v; }

    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }

    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }

    public String getObligatorio() { return obligatorio; }
    public void setObligatorio(String v) { this.obligatorio = v; }

    public String getBase64() { return base64; }
    public void setBase64(String v) { this.base64 = v; }
}
