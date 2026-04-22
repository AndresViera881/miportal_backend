package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;


import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfItemsEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.ItemsResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfItemsJpaRepository extends JpaRepository<WfItemsEntity, Long> {
    @Query(value="select * from wf_items where codigo_proceso = :codigo_proceso and activo='S' order by descripcion  ",nativeQuery = true)
    public List<WfItemsEntity> buscarPorCodigoProceso(@Param("codigo_proceso")Long codigo_proceso);

    @Query(value="select wfi.codigo, wfi.codigo_proceso as codigoProceso, wfi.descripcion,wfi.codigo_proveedor as codigoProveedor, wfi.precio, wfi.genero," +
            "wfi.no_disponible as noDisponible, wfi.tipo, wfi.activo, abp.razon_social as razonSocial\n" +
            "from wf_items wfi\n" +
            "inner join ab_personas abp\n" +
            "on wfi.codigo_proveedor= abp.codigo\n" +
            "where codigo_proceso = :codigoProceso and activo='S' and no_disponible='S' order by descripcion",nativeQuery = true)
    public List<CatalogoResponse> buscarCatalogoItemsPorProceso(@Param("codigoProceso")Long codigoProceso);


    @Query(value="select wfi.codigo, wfi.codigo_proceso as codigoProceso, wfi.descripcion,wfi.codigo_proveedor as codigoProveedor, wfi.precio, wfi.genero," +
            "wfi.no_disponible as noDisponible, wfi.tipo, wfi.activo, abp.razon_social as razonSocial\n" +
            "from wf_items wfi\n" +
            "inner join ab_personas abp\n" +
            "on wfi.codigo_proveedor= abp.codigo\n" +
            "where codigo_proceso = :codigoProceso order by descripcion",nativeQuery = true)
    public List<CatalogoResponse> buscarCatalogoItemsTodosPorProceso(@Param("codigoProceso")Long codigoProceso);


    @Query(value="select wfi.codigo, wfi.codigo_proceso as codigoProceso, wfi.descripcion,wfi.codigo_proveedor as codigoProveedor, wfi.precio, wfi.genero,\n" +
            "            wfi.no_disponible as noDisponible, wfi.tipo, wfi.activo, abp.razon_social as razonSocial\n" +
            "            from wf_items wfi\n" +
            "            inner join ab_personas abp\n" +
            "            on wfi.codigo_proveedor= abp.codigo\n" +
            "            where codigo_proceso = :codigoProceso and genero = :genero and activo='S' order by descripcion",nativeQuery = true)
    public List<CatalogoResponse> buscarPorCodigoProcesoGenero(@Param("codigoProceso")Long codigoProceso,@Param("genero")String genero);

    @Query(value="select * from wf_items where codigo_proceso = :process_code and activo ='S' order by descripcion ",nativeQuery = true)
    public Page<WfItemsEntity> buscarPorProcesoContainig(@Param("process_code")Long process_code, Pageable pageable);

    @Query(value="select wfi.codigo, wfi.codigo_proceso as codigoProceso, wfi.descripcion,wfi.codigo_proveedor as codigoProveedor, wfi.precio, wfi.genero,\n" +
            "            wfi.no_disponible as noDisponible, wfi.tipo, wfi.activo,abp.razon_social as razonSocial," +
            "            abp.primer_apellido  || ' ' ||abp.segundo_apellido|| ' ' ||abp.primer_nombre ||' '|| abp.segundo_nombre as nombresProveedor \n" +
            "            from wf_items wfi" +
            "            inner join ab_personas abp\n" +
            "            on wfi.codigo_proveedor= abp.codigo\n" +
            "            where codigo_proceso = :process_code and activo ='S' order by descripcion ",nativeQuery = true)
    public Page<ItemsResponse> buscarItemsResponsePorProceso(@Param("process_code")Long process_code, Pageable pageable);

    @Query(value="select * from wf_items",nativeQuery = true)
    public Page<WfItemsEntity> listarItemsPorPagina(Pageable pageable);

    @Query(value="select * from wf_items where codigo_proveedor= :codigoProveedor and no_disponible='S' and activo='S' order by descripcion",nativeQuery = true)
    public List<WfItemsEntity> buscarPorProveedor(@Param("codigoProveedor")Long codigoProveedor);

    @Query(value="select * from wf_items where codigo in :codigosItems",nativeQuery = true)
    public List<WfItemsEntity> buscarItemsPorListaCodigos(@Param("codigosItems") List<Long> codigosItems);

    @Query(value="select * from wf_items where codigo_proceso= :codigoProceso " +
            "and codigo=COALESCE(:codigo,codigo) " +
            "and codigo_proveedor=COALESCE(:codigoProveedor,codigo_proveedor) " +
            "and descripcion =COALESCE(:descripcion,descripcion) " +
            "and genero=COALESCE(:genero,genero) and activo='S' ",nativeQuery = true)
    public  Page<WfItemsEntity> buscarItemsPorFiltros(@Param("codigoProceso")Long codigoProceso,
                                                      @Param("codigo")Long codigo,
                                                      @Param("codigoProveedor")Long codigoProveedor,
                                                      @Param("descripcion")String descripcion,
                                                      @Param("genero")String genero,Pageable pageable);

    @Query(value="select wfi.codigo as codigo,wfi.descripcion as descripcion, wfi.genero as genero, wfi.codigo_proceso as codigoProceso," +
            "wfi.codigo_proveedor as codigoProveedor, wfi.precio as precio, wfi.no_disponible as noDisponible,abp.razon_social as razonSocial," +
            "abp.primer_apellido  || ' ' ||abp.segundo_apellido|| ' ' ||abp.primer_nombre ||' '|| abp.segundo_nombre as nombresProveedor, \n" +
            "wfi.tipo as tipo, wfi.activo as activo " +
            "from wf_items wfi " +
            "inner join ab_personas abp\n" +
            "on wfi.codigo_proveedor= abp.codigo\n" +
            "where wfi.codigo_proceso= :codigoProceso " +
            "and wfi.codigo=COALESCE(:codigo,wfi.codigo) " +
            "and wfi.codigo_proveedor=COALESCE(:codigoProveedor,wfi.codigo_proveedor) " +
            "and wfi.descripcion =COALESCE(:descripcion,wfi.descripcion) " +
            "and wfi.activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public  Page<ItemsResponse> buscarItemsResponsePorFiltros(@Param("codigoProceso")Long codigoProceso,
                                                              @Param("codigo")Long codigo,
                                                              @Param("codigoProveedor")Long codigoProveedor,
                                                              @Param("descripcion")String descripcion,
                                                              @Param("estadosFiltro") List<String> estadosFiltro,
                                                              Pageable pageable);

    @Query(value="select wfi.codigo as codigo,wfi.descripcion as descripcion, wfi.genero as genero, wfi.codigo_proceso as codigoProceso," +
            "wfi.codigo_proveedor as codigoProveedor, wfi.precio as precio, wfi.no_disponible as noDisponible,abp.razon_social as razonSocial," +
            "abp.primer_apellido  || ' ' ||abp.segundo_apellido|| ' ' ||abp.primer_nombre ||' '|| abp.segundo_nombre as nombresProveedor, \n" +
            "wfi.tipo as tipo, wfi.activo as activo " +
            "from wf_items wfi " +
            "inner join ab_personas abp\n" +
            "on wfi.codigo_proveedor= abp.codigo\n" +
            "where wfi.codigo_proceso= :codigoProceso " +
            "and wfi.codigo=COALESCE(:codigo,wfi.codigo) " +
            "and wfi.codigo_proveedor=COALESCE(:codigoProveedor,wfi.codigo_proveedor) " +
            "and wfi.descripcion =COALESCE(:descripcion,wfi.descripcion) " +
            "and wfi.genero=COALESCE(:genero,wfi.genero) and wfi.activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public  Page<ItemsResponse> buscarItemsUniformesPorFiltros(@Param("codigoProceso")Long codigoProceso,
                                                               @Param("codigo")Long codigo,
                                                               @Param("codigoProveedor")Long codigoProveedor,
                                                               @Param("descripcion")String descripcion,
                                                               @Param("genero")String genero,
                                                               @Param("estadosFiltro") List<String> estadosFiltro,
                                                               Pageable pageable);

    @Query(value="select wfi.codigo as codigo,wfi.descripcion as descripcion, wfi.genero as genero, wfi.codigo_proceso as codigoProceso," +
            "wfi.codigo_proveedor as codigoProveedor, wfi.precio as precio, wfi.no_disponible as noDisponible,abp.razon_social as razonSocial," +
            "abp.primer_apellido  || ' ' ||abp.segundo_apellido|| ' ' ||abp.primer_nombre ||' '|| abp.segundo_nombre as nombresProveedor, \n" +
            "wfi.tipo as tipo, wfi.activo as activo " +
            "from wf_items wfi " +
            "inner join ab_personas abp\n" +
            "on wfi.codigo_proveedor= abp.codigo\n" +
            "where wfi.codigo_proceso= :codigoProceso " +
            "and wfi.codigo=COALESCE(:codigo,wfi.codigo) " +
            "and wfi.codigo_proveedor=COALESCE(:codigoProveedor,wfi.codigo_proveedor) " +
            "and wfi.descripcion =COALESCE(:descripcion,wfi.descripcion) " +
            "and wfi.activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public  Page<ItemsResponse> buscarItemsPorFiltrosCelulares(@Param("codigoProceso")Long codigoProceso,
                                                               @Param("codigo")Long codigo,
                                                               @Param("codigoProveedor")Long codigoProveedor,
                                                               @Param("descripcion")String descripcion,
                                                               @Param("estadosFiltro") List<String> estadosFiltro,
                                                               Pageable pageable);

    @Query(value="select * from wf_items where descripcion = :descripcion",nativeQuery = true)
    public  List<ItemsResponse> buscarItemPorDescripcion(@Param("descripcion")String descripcion);
}
