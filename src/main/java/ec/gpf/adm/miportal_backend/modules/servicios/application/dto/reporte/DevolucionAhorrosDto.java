package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.reporte;

public class DevolucionAhorrosDto {
    private Long   codigo;
    private String identificacion;
    private String nombres;
    private Long   codigoEmpresa;
    private String nombreEmpresa;
    private String numeroCuentaEmpresa;
    private String nombreBanco;
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
    public String getNombres() { return nombres; }
    public void setNombres(String v) { this.nombres = v; }
    public Long getCodigoEmpresa() { return codigoEmpresa; }
    public void setCodigoEmpresa(Long v) { this.codigoEmpresa = v; }
    public String getNombreEmpresa() { return nombreEmpresa; }
    public void setNombreEmpresa(String v) { this.nombreEmpresa = v; }
    public String getNumeroCuentaEmpresa() { return numeroCuentaEmpresa; }
    public void setNumeroCuentaEmpresa(String v) { this.numeroCuentaEmpresa = v; }
    public String getNombreBanco() { return nombreBanco; }
    public void setNombreBanco(String v) { this.nombreBanco = v; }
}
