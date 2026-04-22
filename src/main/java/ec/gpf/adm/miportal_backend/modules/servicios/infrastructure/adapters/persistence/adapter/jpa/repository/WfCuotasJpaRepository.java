package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCuotasEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCuotasPK;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface WfCuotasJpaRepository extends JpaRepository<WfCuotasEntity, WfCuotasPK> {
    @Query(value="select * from wf_cuotas where codigo_proceso = :codigoProceso order by codigo ",nativeQuery = true)
    public Page<WfCuotasEntity> buscarPorProceso(@Param("codigoProceso")Long process_code, Pageable pageable);

    @Query(value="select * from wf_cuotas where codigo_proceso = :codigoProceso and codigo = :codigo",nativeQuery = true)
    public WfCuotasEntity buscarPorCodigo(@Param("codigo")Long codigo,@Param("codigoProceso")Long codigoProceso );

    @Transactional
    @Query(value="delete  from wf_cuotas where codigo_proceso = :codigoProceso and codigo = :codigo",nativeQuery = true)
    public void eliminar(@Param("codigo")Long codigo,@Param("codigoProceso")Long codigoProceso );

    @Query(value="select * from wf_cuotas where codigo_proceso = :codigoProceso ",nativeQuery = true)
    public List<WfCuotasEntity> buscarPorCodigoProceso(@Param("codigoProceso")Long codigoProceso);
}
