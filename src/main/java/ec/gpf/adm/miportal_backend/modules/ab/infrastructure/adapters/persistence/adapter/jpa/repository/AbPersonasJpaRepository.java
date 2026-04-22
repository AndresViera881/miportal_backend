package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbPersonaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AbPersonasJpaRepository extends JpaRepository<AbPersonaEntity, Long> {
    @Query(value="select * from ab_personas p where p.identificacion= :identificacion",nativeQuery = true)
    AbPersonaEntity findByIdentification(@Param("identificacion") String identificacion);
}
