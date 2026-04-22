package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfTallasServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfTallasRepositoryPort;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallas;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfTallasService implements WfTallasServicePortUseCase {

    private final WfTallasRepositoryPort repositoryPort;

    public WfTallasService(WfTallasRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override public Page<WfTallas>    listarTodas(Pageable p) {
        return repositoryPort.listarTodas(p);
    }
    @Override public List<WfTallas>    listarCatalogoTallas() {
        return repositoryPort.listarCatalogoTallas();
    }
    @Override public WfTallas          guardar(WfTallas t) {
        return repositoryPort.guardar(t);
    }
    @Override public WfTallas          buscarPorCodigo(Long id) {
        return repositoryPort.buscarPorCodigo(id).orElse(null);
    }
    @Override public Page<CatalogoDto> buscarFiltrosBusqueda(Long c, String n, List<String> e, Pageable p) {
        return repositoryPort.buscarFiltrosBusqueda(c, n, e, p);
    }
    @Override public void              eliminar(Long id) {
        repositoryPort.eliminar(id);
    }
}
