package ec.gpf.adm.miportal_backend.modules.ab.application.services;

import ec.gpf.adm.miportal_backend.modules.ab.application.port.in.AbCargaNominaServicePort;
import ec.gpf.adm.miportal_backend.modules.ab.application.port.out.AbCargaNominaRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbCargaNomina;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de CargaNomina.
 * Solo depende del output port — nunca toca JPA directamente.
 */

@Service
public class AbCargaNominaService implements AbCargaNominaServicePort{

    private final AbCargaNominaRepositoryPort repositoryPort;

    public AbCargaNominaService(AbCargaNominaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<AbCargaNomina> buscarPorCodigoPersona(Long codigoPersona) {
        return repositoryPort.buscarPorCodigoPersona(codigoPersona);
    }
}
