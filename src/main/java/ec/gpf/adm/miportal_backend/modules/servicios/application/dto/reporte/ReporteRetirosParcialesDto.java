package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.reporte;

public class ReporteRetirosParcialesDto {
    private String identificacion;
    private String nombreEmpleado;
    private String empresa;
    private String banco;
    private String numeroCuenta;
    private String tipoCuenta;
    private String total;
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
    public String getNombreEmpleado() { return nombreEmpleado; }
    public void setNombreEmpleado(String v) { this.nombreEmpleado = v; }
    public String getEmpresa() { return empresa; }
    public void setEmpresa(String v) { this.empresa = v; }
    public String getBanco() { return banco; }
    public void setBanco(String v) { this.banco = v; }
    public String getNumeroCuenta() { return numeroCuenta; }
    public void setNumeroCuenta(String v) { this.numeroCuenta = v; }
    public String getTipoCuenta() { return tipoCuenta; }
    public void setTipoCuenta(String v) { this.tipoCuenta = v; }
    public String getTotal() { return total; }
    public void setTotal(String v) { this.total = v; }
}
