package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.repository;

import ec.gpf.adm.miportal_backend.modules.administracion.application.dto.response.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity.WfDivisionHomeEntity;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.AdminHomeResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfDivisionHomeJpaRepository extends JpaRepository<WfDivisionHomeEntity,Long> {
    @Query(value="select * from wf_division_home where activo='S' order by nombre",nativeQuery = true)
    public List<CatalogoResponse> listardivisionesHome();

    @Query(value="select wfdh.codigo, wfdh.nombre, wfdh.comentario, wfdh.activo," +
            "wfdh.usuario_actualizacion as usuarioActualizacion, wfdh.fecha_actualizacion as fechaActualizacion " +
            "from wf_division_home wfdh where codigo=COALESCE(:codigo,codigo) " +
            "and activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public Page<AdminHomeResponse> buscarFiltrosBusqueda(@Param("codigo")Long codigo,
                                                         @Param("estadosFiltro") List<String> estadosFiltro,
                                                         Pageable pageable);
}
