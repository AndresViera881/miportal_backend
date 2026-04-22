package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfRegistrosPlanDentalRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRegistrosPlanDental;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfRegistrosPlanDentalMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfRgistrosPlanDentalJpaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class WfRegistrosPlanDentalJpaAdapter implements WfRegistrosPlanDentalRepositoryPort {

    private final WfRgistrosPlanDentalJpaRepository jpaRepository;
    private final WfRegistrosPlanDentalMapper mapper;

    public WfRegistrosPlanDentalJpaAdapter(WfRgistrosPlanDentalJpaRepository jpaRepository,
                                           WfRegistrosPlanDentalMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public WfRegistrosPlanDental guardar(WfRegistrosPlanDental registro) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(registro)));
    }

    // buscarPorCodigo usa la PK directa (codigoPersona es el @Id de la entity)
    @Override
    public Optional<WfRegistrosPlanDental> buscarPorCodigo(Long codigo) {
        return jpaRepository.findById(codigo).map(mapper::toDomain);
    }

    @Override
    public void eliminar(Long codigo) {
        jpaRepository.deleteById(codigo);
    }

    // buscarPorCodigoPersona usa la query nativa — mismo resultado que findById
    // pero se mantiene separado por semántica de dominio
    @Override
    public Optional<WfRegistrosPlanDental> buscarPorCodigoPersona(Long codigoPersona) {
        return Optional.ofNullable(
                mapper.toDomain(jpaRepository.buscarPorCodigoPersona(codigoPersona)));
    }


}
