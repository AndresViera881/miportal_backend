package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

public interface ArchivoExcelPagareResponse {
    public String getIdentificacion();
    public String getNombres();
    public String getNumeroCuenta();
    public String getBanco();
    public Double getTotal();
    public String getTipoCuenta();
    public Integer getPlazo();
    public Long getNumeroPagare();
    public Double getTasaInteres();
}
