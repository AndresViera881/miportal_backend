package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.util.Date;

public interface PrestamosConsolidadosProjection {
    Long getCodigoSucursal();
    String getNombreSucursal();
    String getIdentificacion();
    Date getFechaAtencion();
    Date getFechaAcreditacion();
    Date getFechaEntrega();
    Double getMontoTotal();
    Long getCuotaSolicitada();
    Double getValorCuota();
    Double getMontoTotalInteres();
}
