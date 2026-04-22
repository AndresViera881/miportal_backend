package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfAsignacionSupervisorEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfAsignacionSupervisoresJpaRepository extends JpaRepository<WfAsignacionSupervisorEntity,Long> {
    @Query(value="select * from wf_asignacion_supervisor where supervisor_actual=COALESCE(:supervisor_actual,supervisor_actual) " +
            "and activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public Page<WfAsignacionSupervisorEntity> buscarFiltrosBusqueda(@Param("supervisor_actual")String supervisor_actual,
                                                                    @Param("estadosFiltro") List<String> estadosFiltro,
                                                                    Pageable pageable);
}
