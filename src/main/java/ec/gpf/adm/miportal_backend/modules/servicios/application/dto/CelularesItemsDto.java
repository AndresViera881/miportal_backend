package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

import java.util.Date;

/** DTO para CelularesItemsResponse. */
public class CelularesItemsDto {
    private Long   codigoCabecera;
    private Long   codigoItem;
    private Double precioCabecera;
    private String noDisponibleCelularItem;
    private Long   codigoCelular;
    private String descripcionCelular;
    private String nombreUsuario;
    private Date   fechaIngreso;
    private Long   anio;
    private Long   mes;
    private String noDisponibleCabecera;
    private Long   codigoProveedor;
    private String equipoActivo;
    public Long getCodigoCabecera() { return codigoCabecera; }
    public void setCodigoCabecera(Long v) { this.codigoCabecera = v; }
    public Long getCodigoItem() { return codigoItem; }
    public void setCodigoItem(Long v) { this.codigoItem = v; }
    public Double getPrecioCabecera() { return precioCabecera; }
    public void setPrecioCabecera(Double v) { this.precioCabecera = v; }
    public String getNoDisponibleCelularItem() { return noDisponibleCelularItem; }
    public void setNoDisponibleCelularItem(String v) { this.noDisponibleCelularItem = v; }
    public Long getCodigoCelular() { return codigoCelular; }
    public void setCodigoCelular(Long v) { this.codigoCelular = v; }
    public String getDescripcionCelular() { return descripcionCelular; }
    public void setDescripcionCelular(String v) { this.descripcionCelular = v; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }
    public Date getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(Date v) { this.fechaIngreso = v; }
    public Long getAnio() { return anio; }
    public void setAnio(Long v) { this.anio = v; }
    public Long getMes() { return mes; }
    public void setMes(Long v) { this.mes = v; }
    public String getNoDisponibleCabecera() { return noDisponibleCabecera; }
    public void setNoDisponibleCabecera(String v) { this.noDisponibleCabecera = v; }
    public Long getCodigoProveedor() { return codigoProveedor; }
    public void setCodigoProveedor(Long v) { this.codigoProveedor = v; }
    public String getEquipoActivo() { return equipoActivo; }
    public void setEquipoActivo(String v) { this.equipoActivo = v; }
}
