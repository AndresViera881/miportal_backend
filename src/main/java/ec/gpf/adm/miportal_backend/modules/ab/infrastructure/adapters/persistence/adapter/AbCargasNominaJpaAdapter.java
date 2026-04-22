package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbCargaNomina;
import ec.gpf.adm.miportal_backend.modules.ab.application.port.out.AbCargaNominaRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbCargasNominaEntity;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.mapper.AbCargaNominaEntityMapper;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.repository.AbCargasNominaJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;

/**
 * Implementa CargaNominaRepositoryPort (output port).
 * Único punto donde la capa de aplicación toca JPA para CargaNomina.
 */

@Component
public class AbCargasNominaJpaAdapter implements AbCargaNominaRepositoryPort {
    private final AbCargasNominaJpaRepository jpaRepository;
    private final AbCargaNominaEntityMapper   mapper;

    public AbCargasNominaJpaAdapter(AbCargasNominaJpaRepository jpaRepository,
                                    AbCargaNominaEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public List<AbCargaNomina> buscarPorCodigoPersona(Long codigoPersona) {
        return mapper.toDomainList(jpaRepository.buscarPorCodigoPersona(codigoPersona));
    }
}
