package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

public interface ItemsProjection {
    Long getCodigo();
    String getDescripcion();
    String getGenero();
    Long getCodigoProceso();
    Long getCodigoProveedor();
    String getNombresProveedor();
    String getRazonSocial();
    Double getPrecio();
    String getNoDisponible();
    String getTipo();
    String getActivo();
}
