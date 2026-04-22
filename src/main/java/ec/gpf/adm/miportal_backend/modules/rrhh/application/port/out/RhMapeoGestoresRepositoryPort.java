package ec.gpf.adm.miportal_backend.modules.rrhh.application.port.out;

import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhMapeoGestores;

import java.util.List;

/**
 * OUTPUT PORT — persistencia para RhMapeoGestores.
 * Implementado por RhMapeoGestoresJpaAdapter (infrastructure).
 */

public interface RhMapeoGestoresRepositoryPort {
    List<RhMapeoGestores> findAll();
}
