package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCabeceraCelularesServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfCabeceraCelularesRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCabeceraCelulares;
import org.springframework.stereotype.Service;

@Service
public class WfCabeceraCelularesService implements WfCabeceraCelularesServicePortUseCase {

    private final WfCabeceraCelularesRepositoryPort repositoryPort;

    public WfCabeceraCelularesService(WfCabeceraCelularesRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }
    @Override public WfCabeceraCelulares guardar(WfCabeceraCelulares c) {
        return repositoryPort.guardar(c);
    }
}
