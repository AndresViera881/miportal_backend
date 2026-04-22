package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfRangosPermitidosRifaRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRangosPermitidosRifa;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfRangosPermitidosRifaMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfRangoPermitidosRifaJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WfRangosPermitidosRifaJpaAdapter implements WfRangosPermitidosRifaRepositoryPort {

    private final WfRangoPermitidosRifaJpaRepository jpaRepository;
    private final WfRangosPermitidosRifaMapper mapper;

    public WfRangosPermitidosRifaJpaAdapter(WfRangoPermitidosRifaJpaRepository jpaRepository,
                                            WfRangosPermitidosRifaMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<WfRangosPermitidosRifa> listarCatalogoRangos() {
        return mapper.toDomainList(jpaRepository.findAll());
    }
}
