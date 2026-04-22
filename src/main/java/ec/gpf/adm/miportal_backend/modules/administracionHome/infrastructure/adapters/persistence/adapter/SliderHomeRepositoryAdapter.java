package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.out.SliderHomeRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.SliderHome;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.repository.WfSliderHomeJpaRepository;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.rest.dto.mapper.SliderHomeEntityMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Adaptador de persistencia para SliderHome.
 * Implementa el puerto de salida usando JPA.
 */
@Repository
public class SliderHomeRepositoryAdapter implements SliderHomeRepositoryPort {
    private final WfSliderHomeJpaRepository jpaRepository;
    private final SliderHomeEntityMapper entityMapper;

    public SliderHomeRepositoryAdapter(WfSliderHomeJpaRepository jpaRepository,
                                       SliderHomeEntityMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public List<SliderHome> buscarImagenesActivasSlider() {
        return jpaRepository.buscarImagenesActivasSlider()
                .stream()
                .map(entityMapper::toDomain)
                .collect(Collectors.toList());
    }
}
