package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfTipoItemsRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTipoItems;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfTipoItemsMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfTipoItemsJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WfTipoItemsJpaAdapter implements WfTipoItemsRepositoryPort {

    private final WfTipoItemsJpaRepository jpaRepository;
    private final WfTipoItemsMapper mapper;

    public WfTipoItemsJpaAdapter(WfTipoItemsJpaRepository jpaRepository,
                                 WfTipoItemsMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<WfTipoItems> listarTodo() {
        return mapper.toDomainList(jpaRepository.findAll());
    }
}
