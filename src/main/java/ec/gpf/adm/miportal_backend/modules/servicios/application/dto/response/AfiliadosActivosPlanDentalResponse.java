package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.util.Date;

public interface AfiliadosActivosPlanDentalResponse {
    public String getNombres();
    public String getIdentificacion();
    public String getNombreEmpresa();
    public String getNombreCarga();
    public String getCiudad();
    public String getTipoPlan();
    public Double getValor();
    public Date getFechaInicio();
    public Date getFechaFin();
    public String getTerminosCondiciones();
}
