package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbImagenesEntity;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbImagenesPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AbImagenesJpaRepository extends JpaRepository<AbImagenesEntity, AbImagenesPK> {
    @Query(value="select  i.* from wf_usuarios pr inner join ab_imagenes i on i.persona= pr.codigo_persona  where nombre_usuario= :usuario and tipo_imagen=1 and ROWNUM=1 order by codigo desc ",nativeQuery = true)
    AbImagenesEntity findOneByUsername(@Param("usuario") String usuario);
}
