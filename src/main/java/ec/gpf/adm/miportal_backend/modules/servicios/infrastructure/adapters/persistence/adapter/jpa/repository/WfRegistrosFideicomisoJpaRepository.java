package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfRegistrosFideicomisoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfRegistrosFideicomisoJpaRepository extends JpaRepository<WfRegistrosFideicomisoEntity,Long> {
    @Query(value="select f.*, (capital_ahorrado+interes_ahorrado) totalAhorrado from wf_registros_fideicomiso f where codigo_persona = :codigo_persona",nativeQuery = true)
    WfRegistrosFideicomisoEntity buscarPorCodigoPersona(@Param("codigo_persona") Long codigo_persona);

    @Query(value="select f.*, (capital_ahorrado+interes_ahorrado) totalAhorrado \n" +
            "from wf_registros_fideicomiso f \n" +
            "inner join ab_personas p\n" +
            "on f.codigo_persona = p.codigo\n" +
            "where p.identificacion = :identificacion",nativeQuery = true)
    List<WfRegistrosFideicomisoEntity> buscarPorIdentificacion(@Param("identificacion") String identificacion);
}
