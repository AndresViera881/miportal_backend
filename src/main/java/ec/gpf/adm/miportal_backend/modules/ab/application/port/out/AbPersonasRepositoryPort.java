package ec.gpf.adm.miportal_backend.modules.ab.application.port.out;


import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbPersona;

import java.util.List;
import java.util.Optional;

/**
 * OUTPUT PORT — lo que la aplicación necesita de persistencia para Persona.
 * Implementado por PersonaJpaAdapter (infrastructure).
 */

public interface AbPersonasRepositoryPort {
    List<AbPersona> findAll();
    AbPersona findByIdentificacion(String identificacion);
}
