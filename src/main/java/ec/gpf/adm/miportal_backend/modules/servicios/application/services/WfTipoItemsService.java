package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfTipoItemsServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfTipoItemsRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTipoItems;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfTipoItemsService implements WfTipoItemsServicePortUseCase {
    private final WfTipoItemsRepositoryPort repositoryPort;

    public WfTipoItemsService(WfTipoItemsRepositoryPort r) {
        this.repositoryPort = r;
    }

    @Override public List<WfTipoItems> listarTodo() {
        return repositoryPort.listarTodo();
    }
}
