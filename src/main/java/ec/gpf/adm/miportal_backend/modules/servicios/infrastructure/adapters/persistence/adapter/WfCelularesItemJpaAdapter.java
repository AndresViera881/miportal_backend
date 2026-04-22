package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CelularesItemsDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfCelularesItemRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelularesItem;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfCelularesItemMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfCelularesItemJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Component
public class WfCelularesItemJpaAdapter implements WfCelularesItemRepositoryPort {

    private final WfCelularesItemJpaRepository jpaRepository;
    private final WfCelularesItemMapper mapper;

    public WfCelularesItemJpaAdapter(WfCelularesItemJpaRepository jpaRepository,
                                     WfCelularesItemMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public WfCelularesItem guardar(WfCelularesItem celularesItem) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(celularesItem)));
    }

    @Override
    public Optional<WfCelularesItem> buscarPorCodigo(Long codigoItem, Long codigoCelular) {
        return Optional.ofNullable(
                mapper.toDomain(jpaRepository.buscarPorCodigo(codigoItem, codigoCelular)));
    }

    @Override
    public void eliminar(Long codigoItem, Long codigoCelular) {
        jpaRepository.eliminar(codigoItem, codigoCelular);
    }

    // saveAll acepta Iterable<Entity> — convertimos Iterable<Domain> → List<Entity> → saveAll → List<Domain>
    @Override
    public List<WfCelularesItem> guardarListaCelularesItem(Iterable<WfCelularesItem> lista) {
        List<ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCelularesItemEntity> entities =
                StreamSupport.stream(lista.spliterator(), false)
                        .map(mapper::toEntity)
                        .collect(Collectors.toList());
        return mapper.toDomainList(jpaRepository.saveAll(entities));
    }

    // Paginado con JOIN wf_celulares + wf_cabecera_celulares
    @Override
    public Page<CelularesItemsDto> listarCelularesPorPlan(Long codigoItem, Pageable pageable) {
        return jpaRepository.listarCelularesPlan(codigoItem, pageable)
                .map(mapper::toDto);
    }

    // Lista sin paginar con JOIN
    @Override
    public List<CelularesItemsDto> listarCelularesPorPlan(Long codigoItem) {
        return mapper.toDtoList(jpaRepository.listarCelularesPlan(codigoItem));
    }

    @Override
    public void actualizarDisponibilidad(Long codigoCabecera, Long codigoItem,
                                         Long codigoCelular, String noDisponible) {
        jpaRepository.actualizarDisponibilidad(codigoCabecera, codigoItem,
                codigoCelular, noDisponible);
    }
}
