package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfRegistrosFideicomisoRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRegistrosFideicomiso;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfRegistrosFideicomisoMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfRegistrosFideicomisoJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WfRegistrosFideicomisoJpaAdapter implements WfRegistrosFideicomisoRepositoryPort {

    private final WfRegistrosFideicomisoJpaRepository jpaRepository;
    private final WfRegistrosFideicomisoMapper mapper;

    public WfRegistrosFideicomisoJpaAdapter(WfRegistrosFideicomisoJpaRepository jpaRepository,
                                            WfRegistrosFideicomisoMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    // La query calcula (capital_ahorrado + interes_ahorrado) en SQL — @Formula
    // lo lee Hibernate al hidratar la entity, el mapper lo pasa al dominio
    @Override
    public Optional<WfRegistrosFideicomiso> buscarPorCodigoPersona(Long codigoPersona) {
        return Optional.ofNullable(
                mapper.toDomain(jpaRepository.buscarPorCodigoPersona(codigoPersona)));
    }

    @Override
    public List<WfRegistrosFideicomiso> buscarPorIdentificacion(String identificacion) {
        return mapper.toDomainList(jpaRepository.buscarPorIdentificacion(identificacion));
    }

    @Override
    public WfRegistrosFideicomiso guardar(WfRegistrosFideicomiso registro) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(registro)));
    }
}
