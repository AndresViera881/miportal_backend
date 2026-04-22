package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.gestionMatrizPrestamos;

import ec.gpf.adm.miportal_backend.modules.administracion.application.dto.response.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.gestionMatrizPrestamos.WfNivelFemsaEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.NivelesFemsaResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfNivelFemsaJpaRepository extends JpaRepository<WfNivelFemsaEntity,Long> {
    @Query(value="select * from wf_niveles_femsa where activo='S' order by descripcion",nativeQuery = true)
    public List<CatalogoResponse> listarNivelesFemsa();

    @Query(value="select wfnf.codigo, wfnf.descripcion,wfnf.limite_mayor as limiteMayor, wfnf.limite_menor as limiteMenor, wfnf.activo," +
            "wfnf.usuario_actualizacion as usuarioActualizacion, wfnf.fecha_actualizacion as fechaActualizacion " +
            "from wf_niveles_femsa wfnf where codigo=COALESCE(:codigo,codigo) " +
            "and descripcion =COALESCE(:descripcion,descripcion) " +
            "and activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public Page<NivelesFemsaResponse> buscarFiltrosBusqueda(@Param("codigo")Long codigo,
                                                            @Param("descripcion")String descripcion,
                                                            @Param("estadosFiltro") List<String> estadosFiltro,
                                                            Pageable pageable);
    @Query(value="select wfnf.codigo,wfnf.descripcion, wfnf.limite_menor as limiteMenor, " +
            "wfnf.limite_mayor as limiteMayor " +
            "from wf_niveles_femsa wfnf where activo='S' order by descripcion",nativeQuery = true)
    public List<NivelesFemsaResponse> listarNivelesFemsaResponse();
}
