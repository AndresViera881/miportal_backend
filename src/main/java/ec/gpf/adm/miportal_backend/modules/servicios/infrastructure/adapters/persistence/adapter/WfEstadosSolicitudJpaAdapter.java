package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfEstadosSolicitudRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfEstadosSolicitud;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfEstadosSolicitudMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfEstadosSolicitudJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WfEstadosSolicitudJpaAdapter implements WfEstadosSolicitudRepositoryPort {

    private final WfEstadosSolicitudJpaRepository jpaRepository;
    private final WfEstadosSolicitudMapper mapper;

    public WfEstadosSolicitudJpaAdapter(WfEstadosSolicitudJpaRepository jpaRepository,
                                        WfEstadosSolicitudMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    // El JpaRepository tiene listarOrdenado() con ORDER BY codigo
    // — usamos ese en lugar de findAll() para respetar el orden original
    @Override
    public List<WfEstadosSolicitud> listarTodo() {
        return mapper.toDomainList(jpaRepository.listarOrdenado());
    }
}
