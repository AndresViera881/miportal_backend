package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfEstadosCelularRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfEstadosCelular;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfEstadosCelularMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfEstadosCelularJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WfEstadosCelularJpaAdapter implements WfEstadosCelularRepositoryPort {

    private final WfEstadosCelularJpaRepository jpaRepository;
    private final WfEstadosCelularMapper mapper;

    public WfEstadosCelularJpaAdapter(WfEstadosCelularJpaRepository jpaRepository,
                                      WfEstadosCelularMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<WfEstadosCelular> listarTodo() {
        return mapper.toDomainList(jpaRepository.findAll());
    }

    @Override
    public List<CatalogoDto> listarCatalogoEstadosCelular() {
        List<CatalogoResponse> responses = jpaRepository.listarCatalogoEstadosCelular();
        return mapper.toCatalogoDtoList(responses);
    }

    @Override
    public Page<WfEstadosCelular> listarTodas(Pageable pageable) {
        return jpaRepository.listarEstadosCelularPorPagina(pageable).map(mapper::toDomain);
    }

    @Override
    public WfEstadosCelular guardar(WfEstadosCelular estadosCelular) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(estadosCelular)));
    }

    @Override
    public Optional<WfEstadosCelular> buscarPorCodigo(Long codigo) {
        return jpaRepository.findById(codigo).map(mapper::toDomain);
    }

    @Override
    public void eliminar(Long codigo) {
        jpaRepository.deleteById(codigo);
    }
}
