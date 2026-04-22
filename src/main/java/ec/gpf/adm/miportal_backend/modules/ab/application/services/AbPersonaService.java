package ec.gpf.adm.miportal_backend.modules.ab.application.services;

import ec.gpf.adm.miportal_backend.modules.ab.application.port.in.AbPersonaServicePort;
import ec.gpf.adm.miportal_backend.modules.ab.application.port.out.AbPersonasRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbPersona;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de Persona.
 * Solo depende del output port — nunca toca JPA directamente.
 */
@Service
public class AbPersonaService implements AbPersonaServicePort {

    private final AbPersonasRepositoryPort repositoryPort;

    public AbPersonaService(AbPersonasRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<AbPersona> findAll() {
        return repositoryPort.findAll();
    }

    @Override
    public AbPersona findByIdentificacion(String identificacion) {
        return repositoryPort.findByIdentificacion(identificacion);
    }
}
