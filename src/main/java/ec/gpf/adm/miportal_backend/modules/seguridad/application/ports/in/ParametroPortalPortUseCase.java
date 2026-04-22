package ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.ParametroCatalogoDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.ParametroPortal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * INPUT PORT — casos de uso para ParametroPortal.
 */

public interface ParametroPortalPortUseCase {
    ParametroPortal guardar(ParametroPortal parametro);
    ParametroPortal buscarPorCodigo(Long codigo);
    void delete(Long codigo);
    Page<ParametroCatalogoDto> buscarFiltrosBusqueda(Long codigoProceso, Pageable pageable);
}
