package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.math.BigDecimal;
import java.util.Date;

public interface SolicitudesPendientesRegistroProjection {
    String getNombreProceso();
    Long getCodigoProceso();
    Date getFechaSolicitud();
    Date getFechaAtencion();
    BigDecimal getValor();
    String getEstadoSolicitud();
    Long getCodigoEstadoSolicitud();
}
