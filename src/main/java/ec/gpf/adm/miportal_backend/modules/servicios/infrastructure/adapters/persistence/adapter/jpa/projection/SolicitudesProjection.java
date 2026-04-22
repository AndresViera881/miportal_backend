package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.math.BigDecimal;
import java.util.Date;

public interface SolicitudesProjection {
    Long getCodigo();
    String getIdentificacion();
    Long getCodigoEstadoCelular();
    Long getCodigoEmpleado();
    Long getCodigoEmpresa();
    String getDescripcionEstadoCelular();
    String getNombreUsuario();
    Date getFechaSolicitud();
    Date getFechaAtencion();
    Date getFechaEntrega();
    String getDescripcion();
    String getLugarEntrega();
    Long getCodigoCentroCostos();
    String getDescripcionCentroCostos();
    BigDecimal getTotal();
    Integer getCuotaSolicitada();
    String getNombres();
    Long getCodigoEstadoSolicitud();
    String getEstadoSolicitud();
    Double getValorEncaje();
    Double getValorCuota();
    Double getTasaInteres();
    String getComentario();
    String getTerminosCondiciones();
}
