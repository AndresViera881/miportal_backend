package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

public interface ArchivoExcelPagareProjection {
    String getIdentificacion();
    String getNombres();
    String getNumeroCuenta();
    String getBanco();
    Double getTotal();
    String getTipoCuenta();
    Integer getPlazo();
    Long getNumeroPagare();
    Double getTasaInteres();
}
