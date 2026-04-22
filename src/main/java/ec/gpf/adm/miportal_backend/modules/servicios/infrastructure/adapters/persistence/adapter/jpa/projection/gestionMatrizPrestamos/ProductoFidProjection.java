package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection.gestionMatrizPrestamos;

import java.util.Date;

public interface ProductoFidProjection {
    Long getCodigo();
    String getCodigoFid();
    String getDescripcion();
    String getDestinoGeneral();
    String getActivo();
    String getUsuarioActualizacion();
    Date getFechaActualizacion();
}
