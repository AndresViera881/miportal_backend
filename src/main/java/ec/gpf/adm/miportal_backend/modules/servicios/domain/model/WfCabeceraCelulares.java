package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.util.Date;

/**
 * Domain model: WF_CABECERA_CELULARES. PK: codigo (long, sequence WF_CCR_SEQ).
 * La relación con WfProveedoresGPF se mantiene en infraestructura.
 */

public class WfCabeceraCelulares {
    private long   codigo;
    private Date fechaIngreso;
    private long   mes;
    private long   anio;
    private String nombreUsuario;
    private long   codigoProveedor;
    private String noDisponible;

    public WfCabeceraCelulares() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public Date getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(Date v) { this.fechaIngreso = v; }
    public long getMes() { return mes; }
    public void setMes(long v) { this.mes = v; }
    public long getAnio() { return anio; }
    public void setAnio(long v) { this.anio = v; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }
    public long getCodigoProveedor() { return codigoProveedor; }
    public void setCodigoProveedor(long v) { this.codigoProveedor = v; }
    public String getNoDisponible() { return noDisponible; }
    public void setNoDisponible(String v) { this.noDisponible = v; }
}
