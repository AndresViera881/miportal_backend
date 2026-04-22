package ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in;

import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.PreguntaResetClave;

import java.util.List;

/**
 * INPUT PORT — casos de uso para PreguntaResetClave.
 */

public interface PreguntaResetClavePortUseCase {
    List<PreguntaResetClave> listarPreguntasResetClave();
}
