package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

public interface PlantillaExtraordinariaResponse {
    public Long getCodigo();
    public Long getCodigoEstadoPlantilla();
    public Long getCodigoProceso();
    public String getDescripcion();
    public String plantillaExtraordinaria();

    public Long getCodigoPersona();
    public Long getCodigoPlantilla();
    public Double getMonto();
    public Double getPlazo();
    public Double getCuota();
    public Long getCodigoMotivoPrestamo();
}
