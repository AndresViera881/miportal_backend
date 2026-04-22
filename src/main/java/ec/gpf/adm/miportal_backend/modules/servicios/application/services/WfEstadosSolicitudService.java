package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfEstadosSolicitudServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfEstadosSolicitudRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfEstadosSolicitud;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfEstadosSolicitudService implements WfEstadosSolicitudServicePortUseCase {

    private final WfEstadosSolicitudRepositoryPort repositoryPort;

    public WfEstadosSolicitudService(WfEstadosSolicitudRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<WfEstadosSolicitud> listarTodo() {
        return repositoryPort.listarTodo();
    }

}

