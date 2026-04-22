package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.util.Date;

public interface AfiliadosActivosPlanDentalProjection {
    String getNombres();
    String getIdentificacion();
    String getNombreEmpresa();
    String getNombreCarga();
    String getCiudad();
    String getTipoPlan();
    Double getValor();
    Date getFechaInicio();
    Date getFechaFin();
    String getTerminosCondiciones();
}
