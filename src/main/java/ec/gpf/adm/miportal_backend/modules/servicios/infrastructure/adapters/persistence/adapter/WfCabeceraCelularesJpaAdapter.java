package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfCabeceraCelularesRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCabeceraCelulares;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfCabeceraCelularesMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfCabecerCelularesJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class WfCabeceraCelularesJpaAdapter implements WfCabeceraCelularesRepositoryPort {

    private final WfCabecerCelularesJpaRepository jpaRepository;
    private final WfCabeceraCelularesMapper mapper;

    public WfCabeceraCelularesJpaAdapter(WfCabecerCelularesJpaRepository jpaRepository,
                                         WfCabeceraCelularesMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public WfCabeceraCelulares guardar(WfCabeceraCelulares cabeceraCelulares) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(cabeceraCelulares)));
    }
}
