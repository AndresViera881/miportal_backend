package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfMovimientosFideicomisoEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfMovimientosFideicomisoPK;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface WfMovimientosFideicomisoJpaRepository extends JpaRepository<WfMovimientosFideicomisoEntity, WfMovimientosFideicomisoPK> {
    @Query(value="select * from wf_movimientos_fideicomiso where codigo_persona = :person_code order by fecha_movimiento desc ",nativeQuery = true)
    public Page<WfMovimientosFideicomisoEntity> buscarPorCodigoPersona(@Param("person_code")Long person_code, Pageable pageable);

    @Query(value="select * from (select * from wf_movimientos_fideicomiso where codigo_persona= :codigoPersona order by codigo desc) where rownum =1",nativeQuery = true)
    public WfMovimientosFideicomisoEntity  buscarUltimoRegistro(@Param("codigoPersona")Long codigoPersona);

    @Query(value="select count(*) from wf_movimientos_fideicomiso where codigo_persona= :codigoPersona and tipo_movimiento='AHO'",nativeQuery = true)
    public Long cantidadAportaciones(@Param("codigoPersona")Long codigoPersona);
}
