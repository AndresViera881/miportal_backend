package ec.gpf.adm.miportal_backend.modules.rrhh.application.port.out;


import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhMapeoMarca;

import java.util.List;

/**
 * OUTPUT PORT — persistencia para RhMapeoMarca.
 * Implementado por RhMapeoMarcaJpaAdapter (infrastructure).
 */

public interface RhMapeoMarcaRepositoryPort {
    List<RhMapeoMarca> findAll();
}
