package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.CatalogoResponseDto;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.out.DivisionHomeRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.DivisionHome;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity.WfDivisionHomeEntity;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity.mapper.DivisionHomeEntityMapper;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.repository.WfDivisionHomeJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class DivisionHomeRepositoryAdapter implements DivisionHomeRepositoryPort {
    private final WfDivisionHomeJpaRepository jpaRepository;
    private final DivisionHomeEntityMapper entityMapper;

    public DivisionHomeRepositoryAdapter(WfDivisionHomeJpaRepository jpaRepository,
                                         DivisionHomeEntityMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }


    @Override
    public List<CatalogoResponseDto> listardivisionesHome() {
        return jpaRepository.listardivisionesHome()
                .stream()
                .map(entityMapper::catalogoToDto)
                .collect(Collectors.toList());
    }

    @Override
    public Page<DivisionHome> buscarFiltrosBusqueda(Long codigo, List<String> estadosFiltro, Pageable pageable) {
        return jpaRepository
                .buscarFiltrosBusqueda(codigo, estadosFiltro, pageable)
                .map(entityMapper::projectionToDomain);
    }

    @Override
    public Optional<DivisionHome> findById(Long codigo) {
        return jpaRepository.findById(codigo).map(entityMapper::toDomain);
    }

    @Override
    public DivisionHome save(DivisionHome divisionHome) {
        WfDivisionHomeEntity entity = entityMapper.toEntity(divisionHome);
        return entityMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public void deleteById(Long codigo) {
        jpaRepository.deleteById(codigo);
    }
}
