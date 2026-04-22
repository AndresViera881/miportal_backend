package ec.gpf.adm.miportal_backend.modules.rrhh.application.services;

import ec.gpf.adm.miportal_backend.modules.rrhh.application.port.in.RhRolNominaSapServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.rrhh.application.port.out.RhRolNominaSapRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de RhRolNominaSap.
 * Refleja exactamente los métodos del RhRolNominaSapService original.
 */
@Service
public class RhRolNominaSapService implements RhRolNominaSapServicePortUseCase {

    private final RhRolNominaSapRepositoryPort rhRolNominaSapRepositoryPort;

    public RhRolNominaSapService(RhRolNominaSapRepositoryPort rhRolNominaSapRepositoryPort) {
        this.rhRolNominaSapRepositoryPort = rhRolNominaSapRepositoryPort;
    }

    @Override
    public List<String> obtenerListaColaboradores(String supervisorActual) {
        return rhRolNominaSapRepositoryPort.buscarColaboradoresSupervisor(supervisorActual);
    }

    @Override
    public int buscarTotalColaboradoresSupervisor(String supervisorRh) {
        return rhRolNominaSapRepositoryPort.buscarCantidadColaboradores(supervisorRh);
    }
}
