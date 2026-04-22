package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.math.BigDecimal;
import java.util.Date;

public interface SolicitudesPendientesRegistroResponse {
    public String getNombreProceso();
    public Long getCodigoProceso();
    public Date getFechaSolicitud();
    public Date getFechaAtencion();
    public BigDecimal getValor();
    public String getEstadoSolicitud();
    public Long getCodigoEstadoSolicitud();
}
