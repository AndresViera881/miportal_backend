package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.DetallePlantillaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillasDetalle;

import java.util.List;

public interface WfPlantillasDetalleRepositoryPort {
    WfPlantillasDetalle guardar(WfPlantillasDetalle detalle);
    List<WfPlantillasDetalle> buscarPorCodigoPlantilla(Long codigoPlantilla);
    void                         eliminarDetallesCodigo(Long codigoPlantilla);
    List<DetallePlantillaDto>    buscarDetallePorCodigoPlantilla(Long codigoPlantilla);
}
