package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.repository;

import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfRolesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WfRolesJpaRepository extends JpaRepository<WfRolesEntity, Integer> {
}
