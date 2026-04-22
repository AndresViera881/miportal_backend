package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbPersona;
import ec.gpf.adm.miportal_backend.modules.ab.application.port.out.AbPersonasRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbPersonaEntity;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.mapper.AbPersonaEntityMapper;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.repository.AbPersonasJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Implementa PersonaRepositoryPort (output port).
 * Único punto donde la capa de aplicación toca JPA para Persona.
 */
@Component
public class AbPersonaJpaAdapter implements AbPersonasRepositoryPort {

    private final AbPersonasJpaRepository jpaRepository;
    private final AbPersonaEntityMapper     mapper;

    public AbPersonaJpaAdapter(AbPersonasJpaRepository jpaRepository,
                               AbPersonaEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public List<AbPersona> findAll() {
        return mapper.toDomainList(jpaRepository.findAll());
    }

    @Override
    public AbPersona findByIdentificacion(String identificacion) {
        return mapper.toDomain(jpaRepository.findByIdentification(identificacion));
    }
}
