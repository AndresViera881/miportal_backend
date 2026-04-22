package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTipoItemsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WfTipoItemsJpaRepository extends JpaRepository<WfTipoItemsEntity,Long> {
}
