package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.adapter;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out.AplicacionRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.Aplicacion;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.mapper.AplicacionEntityMapper;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.repository.WfAplicacionesJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AplicacionJpaAdapter implements AplicacionRepositoryPort {

    private final WfAplicacionesJpaRepository jpaRepository;
    private final AplicacionEntityMapper mapper;

    public AplicacionJpaAdapter(WfAplicacionesJpaRepository jpaRepository,
                                AplicacionEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public Aplicacion findById(String codigo) {
        return jpaRepository.findById(codigo)
                .map(mapper::toDomain)
                .orElse(null);
    }

    @Override
    public List<Aplicacion> getAll() {
        return jpaRepository.getAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}
