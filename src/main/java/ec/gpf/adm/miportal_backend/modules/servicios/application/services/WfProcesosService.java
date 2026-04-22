package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfProcesosServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfProcesosRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfProcesos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfProcesosService implements WfProcesosServicePortUseCase {

    private final WfProcesosRepositoryPort repositoryPort;

    public WfProcesosService(WfProcesosRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public WfProcesos obtenerProcesosPorCodigo(Long id) {
        return repositoryPort.obtenerProcesosPorCodigo(id).orElse(null);
    }
    @Override
    public List<WfProcesos> listarProcesosValidos() {
        return repositoryPort.listarProcesosValidos();
    }
    @Override
    public Page<WfProcesos> listarTodas(Pageable p) {
        return repositoryPort.listarTodas(p);
    }
}
