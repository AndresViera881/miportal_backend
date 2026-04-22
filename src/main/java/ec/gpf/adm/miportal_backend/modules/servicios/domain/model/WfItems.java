package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/**
 * Domain model: WF_ITEMS. PK: codigo (long, sequence WF_ITM_SEQ).
 * imagen es @Lob — se mantiene como byte[] en dominio.
 * base64 es @Transient — campo auxiliar para recibir/enviar desde frontend.
 * La relación con WfProveedoresGPF se mantiene solo en infraestructura.
 */
public class WfItems implements Serializable {
    private long   codigo;
    private String descripcion;
    private String genero;
    private long   codigoProceso;
    private long   codigoProveedor;
    private Double precio;
    private String noDisponible;
    private Long   tipo;
    private String activo;
    private byte[] imagen;
    private String base64;

    public WfItems() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getGenero() { return genero; }
    public void setGenero(String v) { this.genero = v; }
    public long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(long v) { this.codigoProceso = v; }
    public long getCodigoProveedor() { return codigoProveedor; }
    public void setCodigoProveedor(long v) { this.codigoProveedor = v; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double v) { this.precio = v; }
    public String getNoDisponible() { return noDisponible; }
    public void setNoDisponible(String v) { this.noDisponible = v; }
    public Long getTipo() { return tipo; }
    public void setTipo(Long v) { this.tipo = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
    public byte[] getImagen() { return imagen; }
    public void setImagen(byte[] v) { this.imagen = v; }
    public String getBase64() { return base64; }
    public void setBase64(String v) { this.base64 = v; }
}
