package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection.gestionMatrizPrestamos;

import java.util.Date;

public interface NivelesAprobacionProjection {
    Long getCodigo();
    Long getCodigoFid();
    String getDescripcion();
    String getDestinoGeneral();
    String getActivo();
    String getUsuarioActualizacion();
    Date getFechaActualizacion();
}
