package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

public interface ResponseUsuariosFideicomiso {
    public Long getCodigo();
    public String getNombres();
    public String getIdentificacion();
    public Double getMonto();
    public Double getPlazo();
    public Double getCuota();
    public Double getInteres();
    public Double getCodigoMotivoPrestamo();
}
