package ec.gpf.adm.miportal_backend.modules.seguridad.application.services;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.OpcionMenuPortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out.OpcionMenuRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.OpcionMenu;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OpcionMenuService implements OpcionMenuPortUseCase {

    private final OpcionMenuRepositoryPort opcionMenuRepositoryPort;

    public OpcionMenuService(OpcionMenuRepositoryPort opcionMenuRepositoryPort) {
        this.opcionMenuRepositoryPort = opcionMenuRepositoryPort;
    }

    @Override
    public List<OpcionMenu> findMenuByUserName(String userName, String aplicacion) {
        return opcionMenuRepositoryPort.findMenuByUserName(userName, aplicacion);
    }
}
