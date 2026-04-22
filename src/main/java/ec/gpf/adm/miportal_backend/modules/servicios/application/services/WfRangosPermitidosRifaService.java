package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfRangosPermitidosRifaServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfRangosPermitidosRifaRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRangosPermitidosRifa;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfRangosPermitidosRifaService implements WfRangosPermitidosRifaServicePortUseCase {

    private final WfRangosPermitidosRifaRepositoryPort repositoryPort;

    public WfRangosPermitidosRifaService(WfRangosPermitidosRifaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }
    @Override public List<WfRangosPermitidosRifa> listarCatalogoRangos() {
        return repositoryPort.listarCatalogoRangos();
    }
}
