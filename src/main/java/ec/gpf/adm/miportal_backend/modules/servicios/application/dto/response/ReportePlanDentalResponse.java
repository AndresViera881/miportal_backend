package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.util.Date;

public interface ReportePlanDentalResponse {
    public String getDescripcion();
    public Long getCodigoSolicitud();
    public Double getMonto();
    public Date getFechaAtencion();
    public Date getFechaSolicitud();
    public String getNombres();
    public String getTipoPersona();
    public String getIdentificacion();
    public String getTipoIdentificacion();
    public String getNombreCarga();
    public String getEmpresa();
    public String getTerminosCondiciones();
}
