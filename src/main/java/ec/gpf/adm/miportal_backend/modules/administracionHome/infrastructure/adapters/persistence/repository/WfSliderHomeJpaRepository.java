package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.repository;

import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity.WfSliderHomeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface WfSliderHomeJpaRepository extends JpaRepository<WfSliderHomeEntity,Long> {
    @Query(value="select * from wf_slider_home where activo='S' order by codigo",nativeQuery = true)
    public List<WfSliderHomeEntity> buscarImagenesActivasSlider();
}
