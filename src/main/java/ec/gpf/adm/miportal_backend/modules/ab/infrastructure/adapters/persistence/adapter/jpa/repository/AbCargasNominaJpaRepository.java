package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbCargasNominaEntity;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbCargasNominaPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AbCargasNominaJpaRepository extends JpaRepository<AbCargasNominaEntity, AbCargasNominaPK> {
    @Query(value="select * from ab_cargas_nomina cn where cn.persona= :codigoPersona and carga='S'",nativeQuery = true)
    List<AbCargasNominaEntity> buscarPorCodigoPersona(@Param("codigoPersona") Long codigoPersona);
}
