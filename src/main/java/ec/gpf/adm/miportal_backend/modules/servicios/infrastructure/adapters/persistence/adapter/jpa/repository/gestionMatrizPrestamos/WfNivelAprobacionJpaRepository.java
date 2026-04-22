package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.gestionMatrizPrestamos;

import ec.gpf.adm.miportal_backend.modules.administracion.application.dto.response.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.gestionMatrizPrestamos.WfNivelAprobacionEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.NivelesAprobacionResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfNivelAprobacionJpaRepository extends JpaRepository<WfNivelAprobacionEntity,Long> {
    @Query(value="select * from wf_niveles_aprobacion where activo='S' order by descripcion",nativeQuery = true)
    public List<CatalogoResponse> listarNivelesAprobacion();

    @Query(value="select wfna.codigo, wfna.descripcion, wfna.activo," +
            "wfna.usuario_actualizacion as usuarioActualizacion, wfna.fecha_actualizacion as fechaActualizacion " +
            "from wf_niveles_aprobacion wfna where codigo=COALESCE(:codigo,codigo) " +
            "and descripcion =COALESCE(:descripcion,descripcion) " +
            "and activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public Page<NivelesAprobacionResponse> buscarFiltrosBusqueda(@Param("codigo")Long codigo,
                                                                 @Param("descripcion")String descripcion,
                                                                 @Param("estadosFiltro") List<String> estadosFiltro,
                                                                 Pageable pageable);
}
