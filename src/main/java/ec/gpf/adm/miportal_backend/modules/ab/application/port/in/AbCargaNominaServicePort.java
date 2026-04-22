package ec.gpf.adm.miportal_backend.modules.ab.application.port.in;

import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbCargaNomina;

import java.util.List;

/**
 * INPUT PORT — casos de uso expuestos para CargaNomina.
 * Llamado por WfUsuariosController (seguridad) y AbPersonaController (ab).
 * Implementado por CargaNominaService (application).
 */

public interface AbCargaNominaServicePort {
    List<AbCargaNomina> buscarPorCodigoPersona(Long codigoPersona);
}
