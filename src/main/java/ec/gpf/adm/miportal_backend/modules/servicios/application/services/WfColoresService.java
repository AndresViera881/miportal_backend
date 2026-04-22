package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfColoresServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfColoresRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfColores;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfColoresService implements WfColoresServicePortUseCase {

    private final WfColoresRepositoryPort repositoryPort;

    public WfColoresService(WfColoresRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<WfColores> listarTodo() {
        return repositoryPort.listarTodo();
    }
    @Override
    public Page<WfColores> listarTodas(Pageable p) {
        return repositoryPort.listarTodas(p);
    }
    @Override
    public WfColores guardar(WfColores c) {
        return repositoryPort.guardar(c);
    }
    @Override
    public WfColores buscarPorCodigo(Long id) {
        return repositoryPort.buscarPorCodigo(id).orElse(null);
    }
    @Override
    public List<CatalogoDto> listarCatalogoColores() {
        return repositoryPort.listarCatalogoColores();
    }
    @Override
    public Page<CatalogoDto> buscarFiltrosBusqueda(Long c, String n, List<String> e, Pageable p) {
        return repositoryPort.buscarFiltrosBusqueda(c, n, e, p);
    }
    @Override
    public void              eliminar(Long id) {
        repositoryPort.eliminar(id);
    }
}
