package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfTallasRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallas;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfTallasMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfTallasJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WfTallasJpaAdapter implements WfTallasRepositoryPort {

    private final WfTallasJpaRepository jpaRepository;
    private final WfTallasMapper mapper;

    public WfTallasJpaAdapter(WfTallasJpaRepository jpaRepository, WfTallasMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Page<WfTallas> listarTodas(Pageable pageable) {
        return jpaRepository.listarTallasPorPagina(pageable).map(mapper::toDomain);
    }

    @Override
    public List<WfTallas> listarCatalogoTallas() {
        return mapper.toDomainList(jpaRepository.listarCatalogoTallas());
    }

    @Override
    public WfTallas guardar(WfTallas tallas) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(tallas)));
    }

    @Override
    public Optional<WfTallas> buscarPorCodigo(Long codigo) {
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
