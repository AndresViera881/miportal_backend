package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

public interface DevolucionAhorrosProjection {
    Long getCodigo();
    String getIdentificacion();
    String getNombres();
    Long getCodigoEmpresa();
    String getNombreEmpresa();
    String getNumeroCuentaEmpresa();
    String getNombreBanco();
}
