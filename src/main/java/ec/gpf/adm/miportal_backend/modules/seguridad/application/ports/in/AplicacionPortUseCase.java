package ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in;

import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.Aplicacion;

/**
 * INPUT PORT — casos de uso para Aplicacion.
 */

public interface AplicacionPortUseCase {
    Aplicacion findById(String codigo);
}
