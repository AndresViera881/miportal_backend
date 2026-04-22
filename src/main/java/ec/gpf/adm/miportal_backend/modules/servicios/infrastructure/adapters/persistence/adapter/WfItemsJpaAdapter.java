package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ItemsDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfItemsRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfItems;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfItemsMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfItemsJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WfItemsJpaAdapter implements WfItemsRepositoryPort {

    private final WfItemsJpaRepository jpaRepository;
    private final WfItemsMapper mapper;

    public WfItemsJpaAdapter(WfItemsJpaRepository jpaRepository, WfItemsMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<WfItems> listarPorCodigoProceso(Long codigoProceso) {
        return mapper.toDomainList(jpaRepository.buscarPorCodigoProceso(codigoProceso));
    }

    @Override
    public List<ItemsDto> buscarItemPorDescripcion(String descripcion) {
        return mapper.toDtoList(jpaRepository.buscarItemPorDescripcion(descripcion));
    }

    // Catálogo filtrado: solo items activos y no_disponible='S' con JOIN proveedor
    @Override
    public List<CatalogoDto> listarCatalogoItemsPorProceso(Long codigoProceso) {
        return mapper.toCatalogoDtoList(jpaRepository.buscarCatalogoItemsPorProceso(codigoProceso));
    }

    // Catálogo completo del proceso (activos e inactivos) con JOIN proveedor
    @Override
    public List<CatalogoDto> listarCatalogoItemsFiltrosPorProceso(Long codigoProceso) {
        return mapper.toCatalogoDtoList(
                jpaRepository.buscarCatalogoItemsTodosPorProceso(codigoProceso));
    }

    @Override
    public List<WfItems> listarItemsPorlistaCodigos(List<Long> codigosItems) {
        return mapper.toDomainList(jpaRepository.buscarItemsPorListaCodigos(codigosItems));
    }

    @Override
    public Page<WfItems> buscarItemsPorFiltros(Long codigoProceso, Long codigo,
                                               Long codigoProveedor, String descripcion,
                                               String genero, Pageable pageable) {
        return jpaRepository.buscarItemsPorFiltros(
                        codigoProceso, codigo, codigoProveedor, descripcion, genero, pageable)
                .map(mapper::toDomain);
    }

    @Override
    public Page<ItemsDto> buscarItemsResponsePorFiltros(Long codigoProceso, Long codigo,
                                                        Long codigoProveedor, String descripcion,
                                                        List<String> estadosFiltros,
                                                        Pageable pageable) {
        return jpaRepository.buscarItemsResponsePorFiltros(
                        codigoProceso, codigo, codigoProveedor, descripcion, estadosFiltros, pageable)
                .map(mapper::toDto);
    }

    @Override
    public Page<ItemsDto> buscarItemsUniformesPorFiltros(Long codigoProceso, Long codigo,
                                                         Long codigoProveedor, String descripcion,
                                                         String genero, List<String> estadosFiltros,
                                                         Pageable pageable) {
        return jpaRepository.buscarItemsUniformesPorFiltros(
                        codigoProceso, codigo, codigoProveedor, descripcion, genero, estadosFiltros, pageable)
                .map(mapper::toDto);
    }

    @Override
    public Page<ItemsDto> buscarItemsPorFiltrosCelulares(Long codigoProceso, Long codigo,
                                                         Long codigoProveedor, String descripcion,
                                                         List<String> estadosFiltros,
                                                         Pageable pageable) {
        return jpaRepository.buscarItemsPorFiltrosCelulares(
                        codigoProceso, codigo, codigoProveedor, descripcion, estadosFiltros, pageable)
                .map(mapper::toDto);
    }

    @Override
    public List<CatalogoDto> buscarPorCodigoProcesoGenero(Long codigoProceso, String genero) {
        return mapper.toCatalogoDtoList(
                jpaRepository.buscarPorCodigoProcesoGenero(codigoProceso, genero));
    }

    @Override
    public List<WfItems> buscarPorCodigoProveedor(Long codigoProveedor) {
        return mapper.toDomainList(jpaRepository.buscarPorProveedor(codigoProveedor));
    }

    @Override
    public Page<WfItems> buscarPorProceso(Long codigoProceso, Pageable pageable) {
        return jpaRepository.buscarPorProcesoContainig(codigoProceso, pageable)
                .map(mapper::toDomain);
    }

    @Override
    public Page<ItemsDto> buscarItemsResponsePorProceso(Long codigoProceso, Pageable pageable) {
        return jpaRepository.buscarItemsResponsePorProceso(codigoProceso, pageable)
                .map(mapper::toDto);
    }

    @Override
    public Page<WfItems> listarTodas(Pageable pageable) {
        return jpaRepository.listarItemsPorPagina(pageable).map(mapper::toDomain);
    }

    @Override
    public WfItems guardar(WfItems items) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(items)));
    }

    @Override
    public Optional<WfItems> buscarPorCodigo(Long codigo) {
        return jpaRepository.findById(codigo).map(mapper::toDomain);
    }

    @Override
    public void eliminar(Long codigo) {
        jpaRepository.deleteById(codigo);
    }
}
