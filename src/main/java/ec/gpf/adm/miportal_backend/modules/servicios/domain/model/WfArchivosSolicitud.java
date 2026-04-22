package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;
import java.util.Date;

/**
 * Domain model: WF_ARCHIVOS_SOLICITUD. PK: codigo (long, sequence WF_ARC_SEQ).
 * fechaCreacion se setea por @PrePersist.
 * tamanoConFormato, descripcionDocumento y base64 son @Transient.
 */
public class WfArchivosSolicitud implements Serializable {
    private long   codigo;
    private String mimeType;
    private String fileName;
    private String fullFileName;
    private String titulo;
    private String descripcion;
    private Date   fechaCreacion;
    private String nombreUsuario;
    private byte[] contenido;
    private Long   tamano;
    private String tamanoConFormato;        // @Transient
    private Long   codigoSolicitudColaborador;
    private String archivoEmergente;
    private Long   codigoDocumento;
    private String validacionSolicitud;
    private String usuarioValidacion;
    private String descripcionDocumento;    // @Transient
    private String base64;                  // @Transient

    public WfArchivosSolicitud() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public String getMimeType() { return mimeType; }
    public void setMimeType(String v) { this.mimeType = v; }
    public String getFileName() { return fileName; }
    public void setFileName(String v) { this.fileName = v; }
    public String getFullFileName() { return fullFileName; }
    public void setFullFileName(String v) { this.fullFileName = v; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String v) { this.titulo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public Date getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Date v) { this.fechaCreacion = v; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }
    public byte[] getContenido() { return contenido; }
    public void setContenido(byte[] v) { this.contenido = v; }
    public Long getTamano() { return tamano; }
    public void setTamano(Long v) { this.tamano = v; }
    public String getTamanoConFormato() { return tamanoConFormato; }
    public void setTamanoConFormato(String v) { this.tamanoConFormato = v; }
    public Long getCodigoSolicitudColaborador() { return codigoSolicitudColaborador; }
    public void setCodigoSolicitudColaborador(Long v) { this.codigoSolicitudColaborador = v; }
    public String getArchivoEmergente() { return archivoEmergente; }
    public void setArchivoEmergente(String v) { this.archivoEmergente = v; }
    public Long getCodigoDocumento() { return codigoDocumento; }
    public void setCodigoDocumento(Long v) { this.codigoDocumento = v; }
    public String getValidacionSolicitud() { return validacionSolicitud; }
    public void setValidacionSolicitud(String v) { this.validacionSolicitud = v; }
    public String getUsuarioValidacion() { return usuarioValidacion; }
    public void setUsuarioValidacion(String v) { this.usuarioValidacion = v; }
    public String getDescripcionDocumento() { return descripcionDocumento; }
    public void setDescripcionDocumento(String v) { this.descripcionDocumento = v; }
    public String getBase64() { return base64; }
    public void setBase64(String v) { this.base64 = v; }
}
