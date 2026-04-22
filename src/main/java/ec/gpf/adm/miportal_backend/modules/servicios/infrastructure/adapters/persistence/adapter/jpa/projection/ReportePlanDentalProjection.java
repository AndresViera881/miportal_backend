package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.util.Date;

public interface ReportePlanDentalProjection {
    String getDescripcion();
    Long getCodigoSolicitud();
    Double getMonto();
    Date getFechaAtencion();
    Date getFechaSolicitud();
    String getNombres();
    String getTipoPersona();
    String getIdentificacion();
    String getTipoIdentificacion();
    String getNombreCarga();
    String getEmpresa();
    String getTerminosCondiciones();
}
