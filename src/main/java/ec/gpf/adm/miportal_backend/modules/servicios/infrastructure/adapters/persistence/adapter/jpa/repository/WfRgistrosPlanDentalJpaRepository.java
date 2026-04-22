package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfRegistrosPlanDentalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface WfRgistrosPlanDentalJpaRepository extends JpaRepository<WfRegistrosPlanDentalEntity,Long> {
    @Query(value="select * from wf_registros_plan_dental  where codigo_persona = :codigoPersona",nativeQuery = true)
    WfRegistrosPlanDentalEntity buscarPorCodigoPersona(@Param("codigoPersona") Long codigoPersona);
}
