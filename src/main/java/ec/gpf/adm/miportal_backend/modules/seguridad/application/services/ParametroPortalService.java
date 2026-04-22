package ec.gpf.adm.miportal_backend.modules.seguridad.application.services;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.ParametroCatalogoDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.ParametroPortalPortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out.ParametroPortalRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.ParametroPortal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ParametroPortalService implements ParametroPortalPortUseCase {

    private final ParametroPortalRepositoryPort parametroPortalRepositoryPort;

    public ParametroPortalService(ParametroPortalRepositoryPort parametroPortalRepositoryPort) {
        this.parametroPortalRepositoryPort = parametroPortalRepositoryPort;
    }

    @Override
    public ParametroPortal guardar(ParametroPortal parametro) {
        return parametroPortalRepositoryPort.save(parametro);
    }

    @Override
    public ParametroPortal buscarPorCodigo(Long codigo) {
        return parametroPortalRepositoryPort.findById(codigo);
    }

    @Override
    public void delete(Long codigo) {
        parametroPortalRepositoryPort.deleteById(codigo);
    }

    @Override
    public Page<ParametroCatalogoDto> buscarFiltrosBusqueda(Long codigoProceso, Pageable pageable) {
        return parametroPortalRepositoryPort.buscarFiltrosBusqueda(codigoProceso, pageable);
    }
}
