package ec.gpf.adm.miportal_backend.modules.servicios.application.services.gestionMatrizPrestamos;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.NivelesAprobacionDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfNivelAprobacionServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfNivelAprobacionRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfNivelAprobacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfNivelAprobacionService implements WfNivelAprobacionServicePortUseCase {

    private final WfNivelAprobacionRepositoryPort repositoryPort;

    public WfNivelAprobacionService(WfNivelAprobacionRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public WfNivelAprobacion guardar(WfNivelAprobacion nivel) {
        return repositoryPort.guardar(nivel);
    }

    @Override
    public WfNivelAprobacion buscarPorCodigo(Long codigo) {
        return repositoryPort.buscarPorCodigo(codigo).orElse(null);
    }

    @Override
    public Page<NivelesAprobacionDto> buscarFiltrosBusqueda(Long codigo, String descripcion,
                                                            List<String> estadosFiltros, Pageable pageable) {
        return repositoryPort.buscarFiltrosBusqueda(codigo, descripcion, estadosFiltros, pageable);
    }

    @Override
    public List<CatalogoDto> listarCatalogoNivelesAprobacion() {
        return repositoryPort.listarCatalogoNivelesAprobacion();
    }
}
