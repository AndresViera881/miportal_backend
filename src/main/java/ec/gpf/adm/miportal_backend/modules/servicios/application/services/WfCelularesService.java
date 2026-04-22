package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCelularesEmpleadosServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCelularesServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfCelularesRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelulares;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfCelularesService implements WfCelularesServicePortUseCase {

    private final WfCelularesRepositoryPort repositoryPort;

    public WfCelularesService(WfCelularesRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override public Page<CatalogoDto> listarTodas(Pageable p) {
        return repositoryPort.listarTodas(p);
    }
    @Override public List<CatalogoDto>   listarCatalogoCelulares() {
        return repositoryPort.listarCatalogoCelulares();
    }
    @Override public List<WfCelulares> listarCelularesPorlistaCodigos(List<Long> cs) {
        return repositoryPort.listarCelularesPorlistaCodigos(cs);
    }
    @Override public WfCelulares         guardar(WfCelulares c) {
        return repositoryPort.guardar(c);
    }
    @Override public WfCelulares         buscarPorCodigo(Long id) {
        return repositoryPort.buscarPorCodigo(id).orElse(null);
    }
    @Override public Page<CatalogoDto>   buscarFiltrosBusqueda(Long c, String n, List<String> e, Pageable p) {
        return repositoryPort.buscarFiltrosBusqueda(c, n, e, p);
    }
    @Override public void                eliminar(Long id) {
        repositoryPort.eliminar(id);
    }
}
