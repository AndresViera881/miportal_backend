package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection.gestionMatrizPrestamos;

import java.util.Date;

public interface TiposPrestamosProjection {
    Long getCodigo();
    Long getCodigoProducto();
    String getDescripcionProducto();
    String getDestinoGeneral();
    String getCodigoFid();
    String getDescripcionNivelFemsa();
    int getLimiteMenor();
    int getLimiteMayor();
    Long getCodigoNivelFemsa();
    String getCodigosNivelAprobacion();
    Double getEncaje();
    Double getTasaNominal();
    Double getMontoMax();
    Double getMontoMin();
    int getPlazoMax();
    int getPlazoMin();
    String getActivo();
    String getUsuarioActualizacion();
    Date getFechaActualizacion();
}
