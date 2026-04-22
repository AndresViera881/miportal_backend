package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.rrhh.application.port.out.RhMapeoGestoresRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhMapeoGestores;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.adapter.jpa.mapper.RrhhEntityMapper;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.adapter.repository.RhMapeoGestoresJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Implementa RhMapeoGestoresRepositoryPort (output port).
 * Único punto donde la capa de aplicación toca JPA para RhMapeoGestores.
 */
@Component
public class RhMapeoGestoresJpaAdapter implements RhMapeoGestoresRepositoryPort {

    private final RhMapeoGestoresJpaRepository jpaRepository;
    private final RrhhEntityMapper mapper;

    public RhMapeoGestoresJpaAdapter(RhMapeoGestoresJpaRepository jpaRepository,
                                     RrhhEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public List<RhMapeoGestores> findAll() {
        return mapper.toGestoresDomainList(jpaRepository.findAll());
    }
}
