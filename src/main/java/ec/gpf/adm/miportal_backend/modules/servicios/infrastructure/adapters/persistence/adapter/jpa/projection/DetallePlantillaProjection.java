package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

public interface DetallePlantillaProjection {
    Long getCodigoItem();
    String getDescripcionItem();
    Double getPrecioItem();
    Double getCantidadMaxima();
    Double getPorcentajeColaborador();
    Double getPorcentajeEmpresa();
    Long getCodigoColor();
    Long getCodigoPersona();
    Long getCodigoProveedor();
    String getRazonSocial();
    String getDescripcionColor();
    Double getValorReferencial();
    String getNoDisponible();
}
