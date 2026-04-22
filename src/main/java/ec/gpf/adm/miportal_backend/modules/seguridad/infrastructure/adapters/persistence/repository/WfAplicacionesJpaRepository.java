package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.repository;

import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfAplicacionesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface WfAplicacionesJpaRepository extends JpaRepository<WfAplicacionesEntity, String> {
    @Query("select a from WfAplicacionesEntity a order by a.codigo")
    public List<WfAplicacionesEntity> getAll();
}
