package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfLineasCelularesRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLineasCelulares;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfLineasCelularesMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfLineasCelularesJpaRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WfLineasCelularesJpaAdapter implements WfLineasCelularesRepositoryPort {

    private final WfLineasCelularesJpaRepository jpaRepository;
    private final WfLineasCelularesMapper mapper;

    public WfLineasCelularesJpaAdapter(WfLineasCelularesJpaRepository jpaRepository,
                                       WfLineasCelularesMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<WfLineasCelulares> listarCatalogo() {
        return mapper.toDomainList(jpaRepository.findAll());
    }

    @Override
    public Page<WfLineasCelulares> listarTodo(Pageable pageable) {
        return jpaRepository.findAll(pageable).map(mapper::toDomain);
    }

    @Override
    public WfLineasCelulares guardar(WfLineasCelulares lineasCelulares) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(lineasCelulares)));
    }

    @Override
    public Optional<WfLineasCelulares> buscarPorCodigo(Long codigo) {
        return jpaRepository.findById(codigo).map(mapper::toDomain);
    }

    @Override
    public void eliminar(Long codigo) {
        jpaRepository.deleteById(codigo);
    }
}
