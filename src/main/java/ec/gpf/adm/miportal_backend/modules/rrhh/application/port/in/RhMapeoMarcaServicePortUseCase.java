package ec.gpf.adm.miportal_backend.modules.rrhh.application.port.in;

import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhMapeoMarca;

import java.util.List;

/**
 * INPUT PORT — casos de uso para RhMapeoMarca.
 * Implementado por RhMapeoMarcaService (application).
 */

public interface RhMapeoMarcaServicePortUseCase {
    List<RhMapeoMarca> listarCatalogoMarcas();
}
