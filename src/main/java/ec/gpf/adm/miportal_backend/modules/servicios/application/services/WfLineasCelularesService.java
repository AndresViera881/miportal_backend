package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfLineasCelularesServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfLineasCelularesRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLineasCelulares;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfLineasCelularesService implements WfLineasCelularesServicePortUseCase {

    private final WfLineasCelularesRepositoryPort repositoryPort;

    public WfLineasCelularesService(WfLineasCelularesRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override public List<WfLineasCelulares> listarCatalogo() {
        return repositoryPort.listarCatalogo();
    }
    @Override public Page<WfLineasCelulares> listarTodo(Pageable p) {
        return repositoryPort.listarTodo(p);
    }
    @Override public WfLineasCelulares        guardar(WfLineasCelulares l) {
        return repositoryPort.guardar(l);
    }
    @Override public WfLineasCelulares        buscarPorCodigo(Long id) {
        return repositoryPort.buscarPorCodigo(id).orElse(null);
    }
    @Override public void                     eliminar(Long id) {
        repositoryPort.eliminar(id);
    }
}
