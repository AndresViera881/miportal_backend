package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfTablaPrestamosRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablaPrestamos;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfTablaPrestamosMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfTablaPrestamosJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WfTablaPrestamosJpaAdapter implements WfTablaPrestamosRepositoryPort {
    private final WfTablaPrestamosJpaRepository jpaRepository;
    private final WfTablaPrestamosMapper mapper;

    public WfTablaPrestamosJpaAdapter(WfTablaPrestamosJpaRepository jpaRepository,
                                      WfTablaPrestamosMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<WfTablaPrestamos> buscarTodo() {
        return mapper.toDomainList(jpaRepository.findAll());
    }
}
