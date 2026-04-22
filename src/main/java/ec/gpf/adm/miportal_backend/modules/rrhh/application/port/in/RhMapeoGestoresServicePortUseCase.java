package ec.gpf.adm.miportal_backend.modules.rrhh.application.port.in;

import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhMapeoGestores;

import java.util.List;

/**
 * INPUT PORT — casos de uso para RhMapeoGestores.
 * Implementado por RhMapeoGestoresService (application).
 */

public interface RhMapeoGestoresServicePortUseCase {
    List<RhMapeoGestores> listarTodo();
}
