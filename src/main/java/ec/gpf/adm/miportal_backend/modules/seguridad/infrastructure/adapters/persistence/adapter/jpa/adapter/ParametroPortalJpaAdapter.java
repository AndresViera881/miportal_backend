package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.adapter;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.ParametroCatalogoDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out.ParametroPortalRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.ParametroPortal;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.mapper.ParametroPortalEntityMapper;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.repository.WfParametrosNuestroPortalJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

@Component
public class ParametroPortalJpaAdapter implements ParametroPortalRepositoryPort {

    private final WfParametrosNuestroPortalJpaRepository jpaRepository;
    private final ParametroPortalEntityMapper mapper;

    public ParametroPortalJpaAdapter(WfParametrosNuestroPortalJpaRepository jpaRepository,
                                     ParametroPortalEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public ParametroPortal save(ParametroPortal parametro) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(parametro)));
    }

    @Override
    public ParametroPortal findById(Long codigo) {
        return jpaRepository.findById(codigo)
                .map(mapper::toDomain)
                .orElse(null);
    }

    @Override
    public void deleteById(Long codigo) {
        jpaRepository.deleteById(codigo);
    }

    @Override
    public Page<ParametroCatalogoDto> buscarFiltrosBusqueda(Long codigoProceso, Pageable pageable) {
        return mapper.toCatalogoDtoPage(jpaRepository.buscarFiltrosBusqueda(codigoProceso, pageable));
    }
}
