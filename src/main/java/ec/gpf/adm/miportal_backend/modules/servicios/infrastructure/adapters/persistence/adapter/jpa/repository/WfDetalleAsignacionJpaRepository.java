package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfDetalleAsignacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface WfDetalleAsignacionJpaRepository extends JpaRepository<WfDetalleAsignacionEntity,Long> {
    @Transactional
    @Modifying
    @Query(value="delete from wf_detalle_asignacion where codigo_asignacion= :codigoAsignacion",nativeQuery = true)
    public void eliminarDetalleAsignacion(@Param("codigoAsignacion")Long codigoAsignacion);
}
