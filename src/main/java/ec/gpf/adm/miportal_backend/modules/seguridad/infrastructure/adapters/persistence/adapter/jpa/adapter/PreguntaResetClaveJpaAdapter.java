package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.adapter;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out.PreguntaResetClaveRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.PreguntaResetClave;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.mapper.PreguntaResetClaveEntityMapper;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.repository.WfPreguntasResetClaveJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PreguntaResetClaveJpaAdapter implements PreguntaResetClaveRepositoryPort {

    private final WfPreguntasResetClaveJpaRepository jpaRepository;
    private final PreguntaResetClaveEntityMapper mapper;

    public PreguntaResetClaveJpaAdapter(WfPreguntasResetClaveJpaRepository jpaRepository,
                                        PreguntaResetClaveEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public List<PreguntaResetClave> findAll() {
        return mapper.toDomainList(jpaRepository.findAll());
    }
}
