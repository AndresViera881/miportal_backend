package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;


import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfColoresRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfColores;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfColoresMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfColoresJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WfColoresJpaAdapter implements WfColoresRepositoryPort {

    private final WfColoresJpaRepository jpaRepository;
    private final WfColoresMapper mapper;

    public WfColoresJpaAdapter(WfColoresJpaRepository jpaRepository,
                               WfColoresMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<WfColores> listarTodo() {
        return mapper.toDomainList(jpaRepository.findAll());
    }

    @Override
    public Page<WfColores> listarTodas(Pageable pageable) {
        // listarColoresPorPagina retorna Page<WfColoresEntity> con query nativa
        return jpaRepository.listarColoresPorPagina(pageable).map(mapper::toDomain);
    }

    @Override
    public WfColores guardar(WfColores colores) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(colores)));
    }

    @Override
    public Optional<WfColores> buscarPorCodigo(Long codigo) {
        return jpaRepository.findById(codigo).map(mapper::toDomain);
    }

    @Override
    public List<CatalogoDto> listarCatalogoColores() {
        List<CatalogoResponse> responses = jpaRepository.listarCatalogoColores();
        return mapper.toCatalogoDtoList(responses);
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
