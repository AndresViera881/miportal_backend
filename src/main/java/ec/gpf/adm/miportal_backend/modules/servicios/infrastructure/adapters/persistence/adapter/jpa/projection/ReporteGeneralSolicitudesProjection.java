package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.util.Date;

public interface ReporteGeneralSolicitudesProjection {
    Long getCodigo();
    String getEmpresa();
    Long getCodigoEmpleado();
    Long getCodigoEmpresa();
    Long getCodigoCentroCostos();
    String getNombreUsuario();
    String getLugarEntrega();
    String getCentroCostos();
    String getTipoPersona();
    String getTipoIdentificacion();
    Double getTotal();
    Date getFechaAtencion();
    Date getFechaSolicitud();
    Date getFechaEntrega();
    String getIdentificacion();
    String getNombres();
    String getTerminosCondiciones();
    String getIdEmpleado();
    String getCentroCostosJde();
    Integer getTotalMovimientos();
    String getCuotaSolicitada();
    String getValorCuota();
}
