package ec.gpf.adm.miportal_backend.modules.rrhh.application.port.out;


import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhRolNominaSap;

import java.util.List;

/**
 * OUTPUT PORT — persistencia para RhRolNominaSap.
 * Implementado por RhRolNominaSapJpaAdapter (infrastructure).
 * Incluye buscarPorIdentificacion aunque el service original
 * no lo expone — existe en el repository y puede usarse en el futuro.
 */

public interface RhRolNominaSapRepositoryPort {
    RhRolNominaSap buscarPorIdentificacion(String identificacion);
    List<String> buscarColaboradoresSupervisor(String supervisorRh);
    int buscarCantidadColaboradores(String supervisorRh);
}
