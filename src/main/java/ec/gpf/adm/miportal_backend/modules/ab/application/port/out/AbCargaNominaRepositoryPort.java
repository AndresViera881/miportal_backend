package ec.gpf.adm.miportal_backend.modules.ab.application.port.out;

import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbCargaNomina;

import java.util.List;


/**
 * OUTPUT PORT — lo que la aplicación necesita de persistencia para CargaNomina.
 * Implementado por CargaNominaJpaAdapter (infrastructure).
 */

public interface AbCargaNominaRepositoryPort {
    List<AbCargaNomina> buscarPorCodigoPersona(Long codigoPersona);
}
