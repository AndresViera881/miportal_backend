package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.util.Date;

public interface PrestamosConsolidadosResponse {
    public Long getCodigoSucursal();
    public String getNombreSucursal();
    public String getIdentificacion();
    public Date getFechaAtencion();
    public Date getFechaAcreditacion();
    public Date getFechaEntrega();
    public Double getMontoTotal();
    public Long getCuotaSolicitada();
    public Double getValorCuota();
    public Double getMontoTotalInteres();
}
