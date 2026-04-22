package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.DetallePlantillaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfPlantillaDetalleServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfPlantillasDetalleRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillasDetalle;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfPlantillaDetalleService implements WfPlantillaDetalleServicePortUseCase {

    private final WfPlantillasDetalleRepositoryPort repositoryPort;
    public WfPlantillaDetalleService(WfPlantillasDetalleRepositoryPort r) {
        this.repositoryPort = r;
    }
    @Override public WfPlantillasDetalle guardar(WfPlantillasDetalle d) {
        return repositoryPort.guardar(d);
    }
    @Override public List<WfPlantillasDetalle> buscarPorCodigoPlantilla(Long cp) {
        return repositoryPort.buscarPorCodigoPlantilla(cp);
    }
    @Override public void                        eliminarDetallesCodigo(Long cp) {
        repositoryPort.eliminarDetallesCodigo(cp);
    }
    @Override public List<DetallePlantillaDto>   buscarDetallePorCodigoPlantilla(Long cp) {
        return repositoryPort.buscarDetallePorCodigoPlantilla(cp);
    }
}
