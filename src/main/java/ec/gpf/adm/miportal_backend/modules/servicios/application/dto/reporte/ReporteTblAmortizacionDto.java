package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.reporte;

import java.math.BigDecimal;
import java.util.Date;

public class ReporteTblAmortizacionDto {
    private String     identificacion;
    private Integer    numeroCuotas;
    private Double     monto;
    private BigDecimal tasaInteres;
    private String     nombres;
    private Long       codigo;
    private String     empresa;
    private Integer    cuota;
    private Date       fechaCuota;
    private Double     capital;
    private Double     alicuota;
    private Double     interes;
    private Double     amortizacion;
    private Double     valor;
    private Double     porcentaje;
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
    public Integer getNumeroCuotas() { return numeroCuotas; }
    public void setNumeroCuotas(Integer v) { this.numeroCuotas = v; }
    public Double getMonto() { return monto; }
    public void setMonto(Double v) { this.monto = v; }
    public BigDecimal getTasaInteres() { return tasaInteres; }
    public void setTasaInteres(BigDecimal v) { this.tasaInteres = v; }
    public String getNombres() { return nombres; }
    public void setNombres(String v) { this.nombres = v; }
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public String getEmpresa() { return empresa; }
    public void setEmpresa(String v) { this.empresa = v; }
    public Integer getCuota() { return cuota; }
    public void setCuota(Integer v) { this.cuota = v; }
    public Date getFechaCuota() { return fechaCuota; }
    public void setFechaCuota(Date v) { this.fechaCuota = v; }
    public Double getCapital() { return capital; }
    public void setCapital(Double v) { this.capital = v; }
    public Double getAlicuota() { return alicuota; }
    public void setAlicuota(Double v) { this.alicuota = v; }
    public Double getInteres() { return interes; }
    public void setInteres(Double v) { this.interes = v; }
    public Double getAmortizacion() { return amortizacion; }
    public void setAmortizacion(Double v) { this.amortizacion = v; }
    public Double getValor() { return valor; }
    public void setValor(Double v) { this.valor = v; }
    public Double getPorcentaje() { return porcentaje; }
    public void setPorcentaje(Double v) { this.porcentaje = v; }
}
