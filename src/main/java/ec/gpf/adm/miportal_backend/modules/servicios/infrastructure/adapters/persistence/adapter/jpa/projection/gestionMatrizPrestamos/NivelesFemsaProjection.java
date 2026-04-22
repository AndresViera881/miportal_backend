package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection.gestionMatrizPrestamos;

import java.util.Date;

public interface NivelesFemsaProjection {
    Long getCodigo();
    String getDescripcion();
    String getActivo();
    Long getLimiteMayor();
    Long getLimiteMenor();
    String getUsuarioActualizacion();
    Date getFechaActualizacion();
}
