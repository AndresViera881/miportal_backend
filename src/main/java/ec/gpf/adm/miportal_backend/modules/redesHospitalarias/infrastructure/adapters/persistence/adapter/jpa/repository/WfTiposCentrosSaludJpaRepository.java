package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.projection.CatalogoRedesResponse;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.projection.RedesHospitalariasFiltroResponse;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.entity.WfTipoCentrosSaludEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfTiposCentrosSaludJpaRepository extends JpaRepository<WfTipoCentrosSaludEntity,Long> {

    @Query(value="select * from wf_tipos_centros_salud where activo='S' order by nombre",nativeQuery = true)
    public List<CatalogoRedesResponse> listarTiposCentrosSslud();

    @Query(value="select wftc.codigo, wftc.nombre, wftc.comentario, wftc.activo," +
            "wftc.usuario_actualizacion as usuarioActualizacion, wftc.fecha_actualizacion as fechaActualizacion " +
            "from wf_tipos_centros_salud wftc where codigo=COALESCE(:codigo,codigo) " +
            "and nombre =COALESCE(:nombre,nombre) " +
            "and activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public Page<RedesHospitalariasFiltroResponse> buscarFiltrosBusqueda(@Param("codigo")Long codigo,
                                                                        @Param("nombre")String nombre,
                                                                        @Param("estadosFiltro") List<String> estadosFiltro,
                                                                        Pageable pageable);
}
