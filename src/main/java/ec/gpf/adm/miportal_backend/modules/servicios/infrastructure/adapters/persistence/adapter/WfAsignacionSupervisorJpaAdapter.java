package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfAsignacionSupervisorRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfAsignacionSupervisor;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfAsignacionSupervisoresJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WfAsignacionSupervisorJpaAdapter implements WfAsignacionSupervisorRepositoryPort {

    private final WfAsignacionSupervisoresJpaRepository jpaRepository;
    private final WfAsignacionSupervisorMapper mapper;

    public WfAsignacionSupervisorJpaAdapter(WfAsignacionSupervisoresJpaRepository jpaRepository,
                                            WfAsignacionSupervisorMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public WfAsignacionSupervisor guardar(WfAsignacionSupervisor asignacion) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(asignacion)));
    }

    @Override
    public Optional<WfAsignacionSupervisor> buscarPorCodigo(Long codigo) {
        return jpaRepository.findById(codigo).map(mapper::toDomain);
    }

    // Query con filtro por supervisor_actual + estados (activo in :estadosFiltro)
    @Override
    public Page<WfAsignacionSupervisor> buscarFiltrosBusqueda(String nombre,
                                                              List<String> estadosFiltros,
                                                              Pageable pageable) {
        return jpaRepository.buscarFiltrosBusqueda(nombre, estadosFiltros, pageable)
                .map(mapper::toDomain);
    }

    @Override
    public void eliminar(Long codigo) {
        jpaRepository.deleteById(codigo);
    }
}
