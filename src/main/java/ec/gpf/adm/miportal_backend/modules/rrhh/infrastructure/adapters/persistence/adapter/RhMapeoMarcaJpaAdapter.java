package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.rrhh.application.port.out.RhMapeoMarcaRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhMapeoMarca;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.adapter.jpa.mapper.RrhhEntityMapper;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.adapter.repository.RhMapeoMarcaJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Implementa RhMapeoMarcaRepositoryPort (output port).
 * Único punto donde la capa de aplicación toca JPA para RhMapeoMarca.
 */
@Component
public class RhMapeoMarcaJpaAdapter implements RhMapeoMarcaRepositoryPort {

    private final RhMapeoMarcaJpaRepository jpaRepository;
    private final RrhhEntityMapper mapper;

    public RhMapeoMarcaJpaAdapter(RhMapeoMarcaJpaRepository jpaRepository,
                                  RrhhEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public List<RhMapeoMarca> findAll() {
        return mapper.toMarcaDomainList(jpaRepository.findAll());
    }
}
