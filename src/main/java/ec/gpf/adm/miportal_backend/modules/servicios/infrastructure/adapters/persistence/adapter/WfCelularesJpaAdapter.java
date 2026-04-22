package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;


import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfCelularesRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelulares;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfCelularesMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfCelularesJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WfCelularesJpaAdapter implements WfCelularesRepositoryPort {

    private final WfCelularesJpaRepository jpaRepository;
    private final WfCelularesMapper mapper;

    public WfCelularesJpaAdapter(WfCelularesJpaRepository jpaRepository,
                                 WfCelularesMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    // listarCelularesPorPagina retorna Page<CatalogoResponse> — ya es projection
    @Override
    public Page<CatalogoDto> listarTodas(Pageable pageable) {
        return jpaRepository.listarCelularesPorPagina(pageable)
                .map(mapper::toCatalogoDto);
    }

    @Override
    public List<CatalogoDto> listarCatalogoCelulares() {
        return mapper.toCatalogoDtoList(jpaRepository.listarCatalogoCelulares());
    }

    // listarCelularesPorlistaCodigosEntity retorna List<WfCelularesEntity> (objeto completo con imagen)
    @Override
    public List<WfCelulares> listarCelularesPorlistaCodigos(List<Long> codigosCelulares) {
        return mapper.toDomainList(
                jpaRepository.listarCelularesPorlistaCodigosEntity(codigosCelulares));
    }

    @Override
    public WfCelulares guardar(WfCelulares celulares) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(celulares)));
    }

    @Override
    public Optional<WfCelulares> buscarPorCodigo(Long codigo) {
        return jpaRepository.findById(codigo).map(mapper::toDomain);
    }

    @Override
    public Page<CatalogoDto> buscarFiltrosBusqueda(Long codigo, String nombre,
                                                   List<String> estadosFiltros,
                                                   Pageable pageable) {
        return jpaRepository.buscarFiltrosBusqueda(codigo, nombre, estadosFiltros, pageable)
                .map(mapper::toCatalogoDto);
    }

    @Override
    public void eliminar(Long codigo) {
        jpaRepository.deleteById(codigo);
    }
}
