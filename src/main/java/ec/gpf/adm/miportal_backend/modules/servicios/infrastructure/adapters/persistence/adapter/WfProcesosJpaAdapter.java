package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfProcesosRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfProcesos;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfProcesosMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfProcesosJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WfProcesosJpaAdapter implements WfProcesosRepositoryPort {

    private final WfProcesosJpaRepository jpaRepository;
    private final WfProcesosMapper mapper;

    public WfProcesosJpaAdapter(WfProcesosJpaRepository jpaRepository,
                                WfProcesosMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<WfProcesos> obtenerProcesosPorCodigo(Long codigoProceso) {
        // La query nativa retorna directamente WfProcesosEntity (no projection)
        return Optional.ofNullable(
                mapper.toDomain(jpaRepository.obtenerProcesosPorCodigo(codigoProceso))
        );
    }

    @Override
    public List<WfProcesos> listarProcesosValidos() {
        return mapper.toDomainList(jpaRepository.listarProcesosValidos());
    }

    @Override
    public Page<WfProcesos> listarTodas(Pageable pageable) {
        return jpaRepository.listarProcesosPorPagina(pageable).map(mapper::toDomain);
    }
}
