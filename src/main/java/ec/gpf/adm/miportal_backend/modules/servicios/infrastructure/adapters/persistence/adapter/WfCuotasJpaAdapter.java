package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfCuotasRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCuotas;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfCuotasMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfCuotasJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WfCuotasJpaAdapter implements WfCuotasRepositoryPort {
    private final WfCuotasJpaRepository jpaRepository;
    private final WfCuotasMapper mapper;

    public WfCuotasJpaAdapter(WfCuotasJpaRepository jpaRepository, WfCuotasMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Page<WfCuotas> buscarPorProceso(Long codigoProceso, Pageable pageable) {
        return jpaRepository.buscarPorProceso(codigoProceso, pageable).map(mapper::toDomain);
    }

    @Override
    public List<WfCuotas> buscarPorCodigoProceso(Long codigoProceso) {
        return mapper.toDomainList(jpaRepository.buscarPorCodigoProceso(codigoProceso));
    }

    @Override
    public WfCuotas guardar(WfCuotas cuotas) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(cuotas)));
    }

    // La query nativa recibe los dos campos de la PK por separado — más simple que
    // construir el @EmbeddedId para findById
    @Override
    public Optional<WfCuotas> buscarPorCodigo(Long codigo, Long codigoProceso) {
        return Optional.ofNullable(
                mapper.toDomain(jpaRepository.buscarPorCodigo(codigo, codigoProceso)));
    }

    @Override
    public void eliminar(Long codigo, Long codigoProceso) {
        jpaRepository.eliminar(codigo, codigoProceso);
    }
}
