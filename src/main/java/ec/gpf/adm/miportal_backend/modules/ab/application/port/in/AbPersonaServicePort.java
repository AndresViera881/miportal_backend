package ec.gpf.adm.miportal_backend.modules.ab.application.port.in;


import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbPersona;

import java.util.List;

/**
 * INPUT PORT — casos de uso expuestos para Persona.
 * Llamado por AbPersonaController (infrastructure).
 * Implementado por PersonaService (application).
 */

public interface AbPersonaServicePort {
    List<AbPersona> findAll();
    AbPersona findByIdentificacion(String identificacion);
}
