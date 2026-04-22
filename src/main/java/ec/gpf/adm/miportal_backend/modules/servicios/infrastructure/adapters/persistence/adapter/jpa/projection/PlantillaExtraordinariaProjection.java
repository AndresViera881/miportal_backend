package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

public interface PlantillaExtraordinariaProjection {
    Long getCodigo();
    Long getCodigoEstadoPlantilla();
    Long getCodigoProceso();
    String getDescripcion();
    String plantillaExtraordinaria();
    Long getCodigoPersona();
    Long getCodigoPlantilla();
    Double getMonto();
    Double getPlazo();
    Double getCuota();
    Long getCodigoMotivoPrestamo();
}
