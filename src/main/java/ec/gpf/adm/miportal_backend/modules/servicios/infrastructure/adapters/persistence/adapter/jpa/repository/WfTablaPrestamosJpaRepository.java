package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTablaPrestamosEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WfTablaPrestamosJpaRepository extends JpaRepository<WfTablaPrestamosEntity,Long> {
}
