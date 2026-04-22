package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfEstadosCelularServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfEstadosCelularRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfEstadosCelular;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfEstadosCelularService implements WfEstadosCelularServicePortUseCase {

    private final WfEstadosCelularRepositoryPort repositoryPort;

    public WfEstadosCelularService(WfEstadosCelularRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }
    @Override public List<WfEstadosCelular> listarTodo() {
        return repositoryPort.listarTodo();
    }
    @Override public List<CatalogoDto>       listarCatalogoEstadosCelular() {
        return repositoryPort.listarCatalogoEstadosCelular();
    }
    @Override public Page<WfEstadosCelular> listarTodas(Pageable p) {
        return repositoryPort.listarTodas(p);
    }
    @Override public WfEstadosCelular        guardar(WfEstadosCelular e) {
        return repositoryPort.guardar(e);
    }
    @Override public WfEstadosCelular        buscarPorCodigo(Long id) {
        return repositoryPort.buscarPorCodigo(id).orElse(null);
    }
    @Override public void                    eliminar(Long id) {
        repositoryPort.eliminar(id);
    }
}
