package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;


import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfLugaresEntregaSolicitudEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfLugaresEntregaSolicitudJpaRepository extends JpaRepository<WfLugaresEntregaSolicitudEntity,Long> {
    @Query(value="select * from wf_lugares_entrega_solicitud",nativeQuery = true)
    public Page<WfLugaresEntregaSolicitudEntity> listarLugarEntregaPorPagina(Pageable pageable);

    @Query(value="select * from wf_lugares_entrega_solicitud where codigo_proceso = :process_code ",nativeQuery = true)
    public Page<WfLugaresEntregaSolicitudEntity> buscarListaPaginadaPorProceso(@Param("process_code")Long process_code, Pageable pageable);

    @Query(value="select * from wf_lugares_entrega_solicitud where codigo_proceso = :codigoProceso  and activo='S' and codigo_sucursal= :codigoSucursal",nativeQuery = true)
    public List<WfLugaresEntregaSolicitudEntity> buscarListaPorProcesoSucursal(@Param("codigoProceso")Long codigoProceso, @Param("codigoSucursal")Long codigoSucursal);

    @Query(value="select * from wf_lugares_entrega_solicitud where codigo_proceso = :codigoProceso and activo='S'",nativeQuery = true)
    public List<CatalogoResponse> buscarListaPorCodigoProceso(@Param("codigoProceso")Long codigoProceso);

    @Query(value="select wfl.codigo as codigo,wfl.descripcion as descripcion,ads.nombre as nombreSucursal,\n" +
            "           wfl.codigo_sucursal as codigoSucursal, wfl.activo as activo\n" +
            "           from wf_lugares_entrega_solicitud wfl\n" +
            "           inner join ad_sucursales ads\n" +
            "           on wfl.codigo_sucursal= ads.codigo\n" +
            "           where wfl.codigo_proceso= :codigoProceso\n" +
            "           and wfl.codigo=COALESCE(:codigo,wfl.codigo)\n" +
            "           and wfl.codigo_sucursal=COALESCE(:codigoSucursal,wfl.codigo_sucursal)\n" +
            "           and wfl.descripcion =COALESCE(:descripcion,wfl.descripcion)\n" +
            "           and wfl.activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public  Page<CatalogoResponse> buscarFiltrosBusqueda(@Param("codigoProceso")Long codigoProceso,
                                                         @Param("codigo")Long codigo,
                                                         @Param("codigoSucursal")Long codigoSucursal,
                                                         @Param("descripcion")String descripcion,
                                                         @Param("estadosFiltro") List<String> estadosFiltro,
                                                         Pageable pageable);
}
