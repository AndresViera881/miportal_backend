package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.reporte;

public class ArchivoExcelPagareDto {
    private String  identificacion;
    private String  nombres;
    private String  numeroCuenta;
    private String  banco;
    private Double  total;
    private String  tipoCuenta;
    private Integer plazo;
    private Long    numeroPagare;
    private Double  tasaInteres;
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
    public String getNombres() { return nombres; }
    public void setNombres(String v) { this.nombres = v; }
    public String getNumeroCuenta() { return numeroCuenta; }
    public void setNumeroCuenta(String v) { this.numeroCuenta = v; }
    public String getBanco() { return banco; }
    public void setBanco(String v) { this.banco = v; }
    public Double getTotal() { return total; }
    public void setTotal(Double v) { this.total = v; }
    public String getTipoCuenta() { return tipoCuenta; }
    public void setTipoCuenta(String v) { this.tipoCuenta = v; }
    public Integer getPlazo() { return plazo; }
    public void setPlazo(Integer v) { this.plazo = v; }
    public Long getNumeroPagare() { return numeroPagare; }
    public void setNumeroPagare(Long v) { this.numeroPagare = v; }
    public Double getTasaInteres() { return tasaInteres; }
    public void setTasaInteres(Double v) { this.tasaInteres = v; }
}
