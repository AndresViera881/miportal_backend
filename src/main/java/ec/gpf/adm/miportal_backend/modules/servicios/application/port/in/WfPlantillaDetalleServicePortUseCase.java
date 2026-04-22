package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.DetallePlantillaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillasDetalle;

import java.util.List;

public interface WfPlantillaDetalleServicePortUseCase {
    WfPlantillasDetalle guardar(WfPlantillasDetalle detalle);
    List<WfPlantillasDetalle> buscarPorCodigoPlantilla(Long codigoPlantilla);
    void                         eliminarDetallesCodigo(Long codigoPlantilla);
    List<DetallePlantillaDto>    buscarDetallePorCodigoPlantilla(Long codigoPlantilla);
}
