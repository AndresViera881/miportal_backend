package ec.gpf.adm.miportal_backend.modules.servicios.application.services.gestionMatrizPrestamos;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.NivelesFemsaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfNivelFemsaServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfNivelFemsaRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfNivelFemsa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfNivelFemsaService implements WfNivelFemsaServicePortUseCase {

    private final WfNivelFemsaRepositoryPort repositoryPort;

    public WfNivelFemsaService(WfNivelFemsaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public WfNivelFemsa guardar(WfNivelFemsa nivel) {
        return repositoryPort.guardar(nivel);
    }

    @Override
    public WfNivelFemsa buscarPorCodigo(Long codigo) {
        return repositoryPort.buscarPorCodigo(codigo).orElse(null);
    }

    @Override
    public Page<NivelesFemsaDto> buscarFiltrosBusqueda(Long codigo, String descripcion,
                                                       List<String> estadosFiltros, Pageable pageable) {
        return repositoryPort.buscarFiltrosBusqueda(codigo, descripcion, estadosFiltros, pageable);
    }

    @Override
    public List<CatalogoDto> listarCatalogoNivelesFemsa() {
        return repositoryPort.listarCatalogoNivelesFemsa();
    }

    @Override
    public List<NivelesFemsaDto> listarCatalogoNivelesFemsaResponse() {
        return repositoryPort.listarCatalogoNivelesFemsaResponse();
    }
}
