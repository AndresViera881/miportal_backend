package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.util.Date;

public interface ReporteGeneralSolicitudesResponse {
    public Long getCodigo();
    public String getEmpresa();
    public Long getCodigoEmpleado();
    public Long getCodigoEmpresa();
    public Long getCodigoCentroCostos();
    public String getNombreUsuario();
    public String getLugarEntrega();
    public String getCentroCostos();
    public String getTipoPersona();
    public String getTipoIdentificacion();
    public Double getTotal();
    public Date getFechaAtencion();
    public Date getFechaSolicitud();
    public Date getFechaEntrega();
    public String getIdentificacion();
    public String getNombres();
    public String getTerminosCondiciones();
    public String getIdEmpleado();
    public String getCentroCostosJde();
    public Integer getTotalMovimientos();
    public String getCuotaSolicitada();
    public String getValorCuota();
}
