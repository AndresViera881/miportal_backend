package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author jolivarez
 * @version 1.0
 * Interfaz de respuesta para listado de  solicitudes del colaborador.
 *
 */
public interface SolicitudesColaboradorResponse {
    public Long getCodigo();
    public Long getCodigoPlantilla();
    public Long getCodigoEmpresa();
    public Long getCodigoProceso();
    public String getIdentificacion();
    public String getDescripcionProceso();
    public String getDescripcionEmpresa();
    public Long getCodigoEstadoCelular();
    public String getDescripcionEstadoCelular();
    public String getDescripcionPlantilla();
    public Long getCodigoEmpleado();
    public Date getFechaSolicitud();
    public Date getFechaAtencion();
    public Long getCodigoLugarEntrega();
    public String getDescripcionLugarEntrega();
    public Date getFechaEntrega();
    public Date getFechaAnulacion();
    public BigDecimal getTotal();
    public BigDecimal getCuotaSolicitada();
    public BigDecimal getValorCuota();
    public BigDecimal getTasaInteres();
    public BigDecimal getValorEncaje();
    public Long getCodigoEstadoSolicitud();
    public String getEstadoSolicitud();
    public String getNuevoAportante();
    public String getComentario();
    public String getNotificacion();
    public String getNombreUsuario();
    public String getDescripcionMotivoPrestamo();
    public String getTerminosCondiciones();
    public String getFechaInicialPlantilla();
    public String getFechaFinalPlantilla();
    public Long getCodigoEstadoPlantilla();
    public String getDescripcionCentroCostos();
}
