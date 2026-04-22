package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.out.AdminHomeRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.AdminHome;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity.WfAdminHomeEntity;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity.mapper.AdminHomeEntityMapper;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.repository.WfAdminHomeJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * ADAPTADOR DE PERSISTENCIA
 *
 * Implementa el puerto de salida usando JPA.
 * Es el único lugar donde JPA y el dominio se conectan.
 *
 * Equivalente a tu WfAdmHomeImpl, pero solo para la parte de persistencia.
 */
@Repository
public class AdminHomeRepositoryAdapter implements AdminHomeRepositoryPort {

    private final WfAdminHomeJpaRepository jpaRepository;
    private final AdminHomeEntityMapper entityMapper;

    public AdminHomeRepositoryAdapter(WfAdminHomeJpaRepository jpaRepository, AdminHomeEntityMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Page<AdminHome> buscarFiltrosBusqueda(String tipo, List<String> estadosFiltro, Pageable pageable) {
        return jpaRepository
                .buscarFiltrosBusqueda(tipo, estadosFiltro, pageable)
                .map(entityMapper::projectionToDomain);
    }

    @Override
    public List<AdminHome> buscarPorTipoContenedorCodigoDivision(Long codigoDivision) {
        return jpaRepository
                .buscarPorTipoContenedorCodigoDivision(codigoDivision)
                .stream()
                .map(entityMapper::projectionToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<AdminHome> buscarContenedoresHijos(Long codigoPadre) {
        return jpaRepository
                .buscarContenedoresHijos(codigoPadre)
                .stream()
                .map(entityMapper::projectionToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<AdminHome> buscarPorCodigo(Long codigo) {
        return jpaRepository
                .findById(codigo)
                .map(entityMapper::toDomain);
    }

    @Override
    public void deleteContenedoresInternos(Long codigoDivision) {
        jpaRepository.deleteContenedoresInternos(codigoDivision);
    }

    @Override
    public AdminHome save(AdminHome adminHome) {
        WfAdminHomeEntity entity = entityMapper.toEntity(adminHome);  // AdminHome → Entity
        WfAdminHomeEntity saved = jpaRepository.save(entity);
        return entityMapper.toDomain(saved);
    }

    @Override
    public void deleteById(Long codigo) {
        jpaRepository.deleteById(codigo);
    }
}
