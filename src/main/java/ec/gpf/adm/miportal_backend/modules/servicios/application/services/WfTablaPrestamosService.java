package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfTablaPrestamosServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfTablaPrestamosRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablaPrestamos;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfTablaPrestamosService implements WfTablaPrestamosServicePortUseCase {

    private final WfTablaPrestamosRepositoryPort repositoryPort;
    public WfTablaPrestamosService(WfTablaPrestamosRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }
    @Override public List<WfTablaPrestamos> buscarTodo() {
        return repositoryPort.buscarTodo();
    }
}
