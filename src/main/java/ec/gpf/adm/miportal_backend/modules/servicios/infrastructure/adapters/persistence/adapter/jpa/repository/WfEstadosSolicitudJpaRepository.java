package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfEstadosSolicitudEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface WfEstadosSolicitudJpaRepository extends JpaRepository<WfEstadosSolicitudEntity,Long> {
    @Query(value="select * from wf_estados_solicitud order by codigo",nativeQuery = true)
    public List<WfEstadosSolicitudEntity> listarOrdenado();
}
