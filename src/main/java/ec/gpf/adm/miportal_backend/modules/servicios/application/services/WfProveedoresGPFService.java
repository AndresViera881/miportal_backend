package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ResponseProveedoresGPFDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfProveedoresGPFServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfProveedoresGPFRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfProveedoresGPFService implements WfProveedoresGPFServicePortUseCase {

    private final WfProveedoresGPFRepositoryPort repositoryPort;

    public WfProveedoresGPFService(WfProveedoresGPFRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<ResponseProveedoresGPFDto> listarTodo() {
        return repositoryPort.listarTodo();
    }
}
