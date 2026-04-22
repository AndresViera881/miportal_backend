package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.repository;

import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfOpcionesMenuEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfOpcionesMenuJpaRepository extends JpaRepository<WfOpcionesMenuEntity,String> {
    @Query(value="select distinct ome.* from wf_opciones_menu_rol omr, wf_roles_usuario ru, wf_opciones_menu ome " +
            "where omr.codigo_rol= ru.codigo_rol  " +
            "and omr.codigo_opcion_menu = ome.codigo " +
            "and ru.nombre_usuario= :user_name " +
            "and codigo_aplicacion= :aplication " +
            "order by orden ,codigo_padre",
            nativeQuery = true)
    List<WfOpcionesMenuEntity> findMenuByUserName(@Param("user_name") String user_name, @Param("aplication") String aplication);
}
