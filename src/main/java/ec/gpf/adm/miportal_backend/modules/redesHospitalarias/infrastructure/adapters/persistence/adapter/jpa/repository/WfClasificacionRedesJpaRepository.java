package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.administracion.application.dto.response.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.projection.CatalogoRedesResponse;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.projection.RedesHospitalariasFiltroResponse;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.entity.WfClasificacionRedesEntity;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.response.RedesHospitalariasResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfClasificacionRedesJpaRepository extends JpaRepository<WfClasificacionRedesEntity,Long> {
    @Query(value="select * from wf_clasificacion_redes where activo='S' order by nombre",nativeQuery = true)
    public List<CatalogoRedesResponse> listarClasificacionRedes();

    @Query(value="select wfcr.codigo, wfcr.nombre,wfcr.comentario,wfcr.activo, " +
            " wfcr.usuario_actualizacion as usuarioActualizacion, wfcr.fecha_actualizacion as fechaActualizacion " +
            " from wf_clasificacion_redes wfcr where codigo=COALESCE(:codigo,codigo) " +
            "and nombre =COALESCE(:nombre,nombre) " +
            "and activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public Page<RedesHospitalariasFiltroResponse> buscarFiltrosBusqueda(@Param("codigo")Long codigo,
                                                                        @Param("nombre")String nombre,
                                                                        @Param("estadosFiltro") List<String> estadosFiltro,
                                                                        Pageable pageable);
}
