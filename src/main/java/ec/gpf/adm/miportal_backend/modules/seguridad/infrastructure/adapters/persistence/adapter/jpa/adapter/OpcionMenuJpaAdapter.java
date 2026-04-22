package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.adapter;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out.OpcionMenuRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.OpcionMenu;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.mapper.OpcionMenuEntityMapper;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.repository.WfOpcionesMenuJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OpcionMenuJpaAdapter implements OpcionMenuRepositoryPort {

    private final WfOpcionesMenuJpaRepository jpaRepository;
    private final OpcionMenuEntityMapper mapper;

    public OpcionMenuJpaAdapter(WfOpcionesMenuJpaRepository jpaRepository,
                                OpcionMenuEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public List<OpcionMenu> findMenuByUserName(String userName, String aplicacion) {
        return mapper.toDomainList(jpaRepository.findMenuByUserName(userName, aplicacion));
    }
}
