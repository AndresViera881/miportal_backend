package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

import java.util.Date;

public class PrestamosConsolidadosDto {
    private Long   codigoSucursal;
    private String nombreSucursal;
    private String identificacion;
    private Date   fechaAtencion;
    private Date   fechaAcreditacion;
    private Date   fechaEntrega;
    private Double montoTotal;
    private Long   cuotaSolicitada;
    private Double valorCuota;
    private Double montoTotalInteres;
    public Long getCodigoSucursal() { return codigoSucursal; }
    public void setCodigoSucursal(Long v) { this.codigoSucursal = v; }
    public String getNombreSucursal() { return nombreSucursal; }
    public void setNombreSucursal(String v) { this.nombreSucursal = v; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
    public Date getFechaAtencion() { return fechaAtencion; }
    public void setFechaAtencion(Date v) { this.fechaAtencion = v; }
    public Date getFechaAcreditacion() { return fechaAcreditacion; }
    public void setFechaAcreditacion(Date v) { this.fechaAcreditacion = v; }
    public Date getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(Date v) { this.fechaEntrega = v; }
    public Double getMontoTotal() { return montoTotal; }
    public void setMontoTotal(Double v) { this.montoTotal = v; }
    public Long getCuotaSolicitada() { return cuotaSolicitada; }
    public void setCuotaSolicitada(Long v) { this.cuotaSolicitada = v; }
    public Double getValorCuota() { return valorCuota; }
    public void setValorCuota(Double v) { this.valorCuota = v; }
    public Double getMontoTotalInteres() { return montoTotalInteres; }
    public void setMontoTotalInteres(Double v) { this.montoTotalInteres = v; }
}
