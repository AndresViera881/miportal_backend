package ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out;

import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.PreguntaResetClave;

import java.util.List;

/**
 * OUTPUT PORT — persistencia para PreguntaResetClave.
 */

public interface PreguntaResetClaveRepositoryPort {
    List<PreguntaResetClave> findAll();
}
