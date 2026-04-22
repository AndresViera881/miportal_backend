package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.repository;


import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfParametrosNuestroPortalEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfParametrosNuestroPortalJpaRepository extends JpaRepository<WfParametrosNuestroPortalEntity,Long> {
    @Query(value="select * from wf_parametros_nuestro_portal where codigo_proceso = :codigoProceso",nativeQuery = true)
    public List<WfParametrosNuestroPortalEntity> listarParametrosPorProceso(@Param("codigoProceso")Long codigoProceso);

    @Query(value="select wfp.codigo, wfp.codigo_proceso as codigoProceso,wfp.nombre as nombreParametro, wfp.descripcion as descripcion, wfp.valor as valor," +
            "wfp.tipo, wfp.texto" +
            " from wf_parametros_nuestro_portal wfp where wfp.codigo_proceso=COALESCE(:codigoProceso,codigo_proceso) order by wfp.codigo asc",nativeQuery = true)
    public Page<CatalogoResponse> buscarFiltrosBusqueda(@Param("codigoProceso")Long codigoProceso,
                                                        Pageable pageable);
}
