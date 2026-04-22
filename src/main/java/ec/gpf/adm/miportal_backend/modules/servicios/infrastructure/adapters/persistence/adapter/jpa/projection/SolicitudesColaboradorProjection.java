package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.math.BigDecimal;
import java.util.Date;

public interface SolicitudesColaboradorProjection {
    Long getCodigo();
    Long getCodigoPlantilla();
    Long getCodigoEmpresa();
    Long getCodigoProceso();
    String getIdentificacion();
    String getDescripcionProceso();
    String getDescripcionEmpresa();
    Long getCodigoEstadoCelular();
    String getDescripcionEstadoCelular();
    String getDescripcionPlantilla();
    Long getCodigoEmpleado();
    Date getFechaSolicitud();
    Date getFechaAtencion();
    Long getCodigoLugarEntrega();
    String getDescripcionLugarEntrega();
    Date getFechaEntrega();
    Date getFechaAnulacion();
    BigDecimal getTotal();
    BigDecimal getCuotaSolicitada();
    BigDecimal getValorCuota();
    BigDecimal getTasaInteres();
    BigDecimal getValorEncaje();
    Long getCodigoEstadoSolicitud();
    String getEstadoSolicitud();
    String getNuevoAportante();
    String getComentario();
    String getNotificacion();
    String getNombreUsuario();
    String getDescripcionMotivoPrestamo();
    String getTerminosCondiciones();
    String getFechaInicialPlantilla();
    String getFechaFinalPlantilla();
    Long getCodigoEstadoPlantilla();
    String getDescripcionCentroCostos();
}
