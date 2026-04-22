package ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.ParametroCatalogoDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.ParametroPortal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * OUTPUT PORT — persistencia para ParametroPortal.
 */

public interface ParametroPortalRepositoryPort {
    ParametroPortal save(ParametroPortal parametro);
    ParametroPortal findById(Long codigo);
    void deleteById(Long codigo);
    Page<ParametroCatalogoDto> buscarFiltrosBusqueda(Long codigoProceso, Pageable pageable);
}
