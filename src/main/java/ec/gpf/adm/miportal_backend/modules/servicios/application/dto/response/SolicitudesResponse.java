package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author jolivarez
 * @version 1.0
 * Interfaz de respuesta para listado solicitudes del colaborador para usuario admin.
 */

public interface SolicitudesResponse {
    public Long getCodigo();
    public String getIdentificacion();
    public Long getCodigoEstadoCelular();
    public Long getCodigoEmpleado();
    public Long getCodigoEmpresa();
    public String getDescripcionEstadoCelular();
    public String getNombreUsuario();
    public Date getFechaSolicitud();
    public Date getFechaAtencion();
    public Date getFechaEntrega();
    public String getDescripcion();
    public String getLugarEntrega();
    public Long getCodigoCentroCostos();
    public String getDescripcionCentroCostos();
    public BigDecimal getTotal();
    public Integer getCuotaSolicitada();
    public String getNombres();
    public Long getCodigoEstadoSolicitud();
    public String getEstadoSolicitud();
    public Double getValorEncaje();
    public Double getValorCuota();
    public Double getTasaInteres();
    public String getComentario();
    public String getTerminosCondiciones();
}
