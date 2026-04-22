package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfProcesosEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfProcesosJpaRepository extends JpaRepository<WfProcesosEntity,Long> {
    @Query(value="select * from wf_procesos where codigo = :codigo_proceso",nativeQuery = true)
    WfProcesosEntity obtenerProcesosPorCodigo(@Param("codigo_proceso") Long codigo_proceso);

    @Query(value="select * from wf_procesos where codigo in(6,8,4,10,24,16,11,1,2,3)",nativeQuery = true)
    public Page<WfProcesosEntity> listarProcesosPorPagina(Pageable pageable);

    @Query(value="select * from wf_procesos where codigo in(6,8,4,10,24,16,11,1,2,3)",nativeQuery = true)
    public List<WfProcesosEntity> listarProcesosValidos();
}
