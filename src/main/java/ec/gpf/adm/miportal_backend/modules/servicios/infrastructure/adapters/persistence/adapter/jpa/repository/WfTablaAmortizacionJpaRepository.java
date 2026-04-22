package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTablasAmortizacionEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTablasAmortizacionPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WfTablaAmortizacionJpaRepository extends JpaRepository<WfTablasAmortizacionEntity, WfTablasAmortizacionPk> {
}
