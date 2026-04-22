package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/**
 * Domain model: WF_LUGARES_ENTREGA_SOLICITUD. PK: codigo (long, sequence WF_LED_SEQ).
 * La relación con AdSucursales se mantiene en infraestructura.
 */
public class WfLugaresEntregaSolicitud implements Serializable {
    private long   codigo;
    private long   codigoProceso;
    private String descripcion;
    private long   codigoSucursal;
    private String direccion;
    private String referencia;
    private String telefono;
    private String activo;

    public WfLugaresEntregaSolicitud() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(long v) { this.codigoProceso = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public long getCodigoSucursal() { return codigoSucursal; }
    public void setCodigoSucursal(long v) { this.codigoSucursal = v; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String v) { this.direccion = v; }
    public String getReferencia() { return referencia; }
    public void setReferencia(String v) { this.referencia = v; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String v) { this.telefono = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
}
