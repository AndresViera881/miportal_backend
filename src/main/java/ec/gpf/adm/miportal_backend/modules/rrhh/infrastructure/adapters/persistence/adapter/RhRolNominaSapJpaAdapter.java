package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.rrhh.application.port.out.RhRolNominaSapRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhRolNominaSap;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.adapter.jpa.mapper.RrhhEntityMapper;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.adapter.repository.RhRolNominaSapJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Implementa RhRolNominaSapRepositoryPort (output port).
 * Único punto donde la capa de aplicación toca JPA para RhRolNominaSap.
 */

@Component
public class RhRolNominaSapJpaAdapter implements RhRolNominaSapRepositoryPort {

    private final RhRolNominaSapJpaRepository jpaRepository;
    private final RrhhEntityMapper mapper;

    public RhRolNominaSapJpaAdapter(RhRolNominaSapJpaRepository jpaRepository,
                                    RrhhEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public RhRolNominaSap buscarPorIdentificacion(String identificacion) {
        return mapper.toDomain(jpaRepository.buscarPorIdentificacion(identificacion));
    }

    @Override
    public List<String> buscarColaboradoresSupervisor(String supervisorRh) {
        return jpaRepository.buscarColaboradoresSupervisor(supervisorRh);
    }

    @Override
    public int buscarCantidadColaboradores(String supervisorRh) {
        return jpaRepository.buscarCantidadColaboradores(supervisorRh);
    }
}
