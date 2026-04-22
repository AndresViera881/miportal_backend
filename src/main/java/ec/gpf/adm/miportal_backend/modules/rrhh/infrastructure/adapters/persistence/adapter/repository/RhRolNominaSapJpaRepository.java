package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.adapter.repository;

import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.entity.RhRolNominaSapEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RhRolNominaSapJpaRepository extends JpaRepository<RhRolNominaSapEntity,String> {
    @Query(value="select * from rh_rol_nomina_sap where identificacion= :identificacion",nativeQuery = true)
    public RhRolNominaSapEntity buscarPorIdentificacion(@Param("identificacion")String identificacion);

    @Query(value="select rhn.identificacion from rh_rol_nomina_sap rhn where rhn.supervisor_rh= :supervisorRh",nativeQuery = true)
    public List<String> buscarColaboradoresSupervisor(@Param("supervisorRh")String supervisorRh);

    @Query(value="select count(*) as totalColaboradores from rh_rol_nomina_sap rhn where rhn.supervisor_rh= :supervisorRh",nativeQuery = true)
    public int buscarCantidadColaboradores(@Param("supervisorRh")String supervisorRh);
}
