package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfPlantillasEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.PlantillaExtraordinariaResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.PlantillasResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface WfPlantillasJpaRepository extends JpaRepository<WfPlantillasEntity, Long> {
    /**
     * Obtener  un array de números correspondientes a los códigos de plas plantillas  del proceso enviado.
     */
    @Query(value="select codigo from wf_plantillas where codigo_proceso = :codigo_proceso ",nativeQuery = true)
    public List<Long> obtenerListaCodigosPlantilla(@Param("codigo_proceso")Long codigo_proceso);

    @Query(value="select * from wf_plantillas where codigo_proceso = :process_code and codigo_estado_plantilla=1 order by fecha_final desc ",nativeQuery = true)
    public Page<WfPlantillasEntity> buscarPorProceso(@Param("process_code")Long process_code, Pageable pageable);
    /**
     * Obtener el ultimo registro de la tabla  wf_plantilla
     * @return
     */
    @Query(value="select max(codigo) from wf_plantillas",nativeQuery = true)
    public Long buscarUltimoRegistro();

    /**
     * Obtener la plantilla disponible de acuerdo al tipo de proceso y la fecha actual
     * @param fecha_actual
     * @param codigo_proceso
     * @return
     */
    @Query(value="select * from wf_plantillas where to_date(fecha_inicial,'DD/MM/YY')<= to_date(:fecha_actual,'DD/MM/YYYY') " +
            "and to_date(fecha_final,'DD/MM/YY')>= to_date(:fecha_actual,'DD/MM/YYYY') and codigo_estado_plantilla = 1  and codigo_proceso= :codigo_proceso",nativeQuery = true)
    public List<WfPlantillasEntity> buscarPlantillaDisponible(@Param("fecha_actual") String fecha_actual,@Param("codigo_proceso")Long codigo_proceso);

    @Query(value="select px.codigo_persona as codigoPersona, px.codigo_plantilla as codigoPlantilla, px.monto,px.plazo, px.cuota,px.codigo_motivo_prestamo as codigoMotivoPrestamo," +
            "p.codigo, p.codigo_estado_plantilla as codigoEstadoPlantilla, p.codigo_proceso as codigoProceso, p.descripcion, p.plantilla_extraordinaria as plantillaExtraordinaria" +
            "    from wf_plantilla_extraordinaria  px\n" +
            "    inner join wf_plantillas p\n" +
            "    on px.codigo_plantilla=p.codigo\n" +
            "    where codigo_persona = :codigo_persona",nativeQuery = true)
    public PlantillaExtraordinariaResponse buscarPlantillaExtCodigoPersona(@Param("codigo_persona")Long codigo_persona);

    @Query(value="select *\n" +
            "    from wf_plantillas\n" +
            "    where codigo_proceso = :codigo_proceso and codigo_estado_plantilla = 1",nativeQuery = true)
    public List<WfPlantillasEntity> listaPlantillaporProceso(@Param("codigo_proceso")Long codigo_proceso);

//    @Query(value="select * from wf_plantillas where codigo_proceso = :codigoProceso and codigo_empresa= :codigoEmpresa " +
//            "and codigo_estado_plantilla=1  and to_date(fecha_final,'YYYY-MM-DD') <= to_date(:fechaActual,'YYYY-MM-DD')",nativeQuery = true)
//    public WfPlantillasEntity buscarPlantillaPorProcesoEmpresa(@Param("codigoProceso")Long codigoProceso,
//                                                               @Param("codigoEmpresa")Long codigoEmpresa,
//                                                               @Param("fechaActual") String fechaActual);

    @Query(value="select * from wf_plantillas where codigo_proceso = :codigoProceso and codigo_marca= :codigoMarca " +
            "and codigo_estado_plantilla=1  and to_date(fecha_final,'YYYY-MM-DD') <= to_date(:fechaActual,'YYYY-MM-DD')",nativeQuery = true)
    public WfPlantillasEntity buscarPlantillaPorProcesoMarca(@Param("codigoProceso")Long codigoProceso,
                                                             @Param("codigoMarca")String codigoMarca,
                                                             @Param("fechaActual") String fechaActual);

    @Query(value="select * from wf_plantillas where codigo_proceso = :codigoProceso and codigo_sucursal= :codigoSucursal " +
            "and codigo_estado_plantilla=1  and to_date(fecha_final,'YYYY-MM-DD') <= to_date(:fechaActual,'YYYY-MM-DD')",nativeQuery = true)
    public WfPlantillasEntity buscarPlantillaPorProcesoSucursal(@Param("codigoProceso")Long codigoProceso,
                                                                @Param("codigoSucursal")Long codigoSucursal,
                                                                @Param("fechaActual") String fechaActual);

    @Query(value="select * from wf_plantillas where codigo_proceso = :codigoProceso and codigo_regional= :codigoRegional " +
            "and codigo_estado_plantilla=1",nativeQuery = true)
    public WfPlantillasEntity buscarPlantillaPorProcesoRegional(@Param("codigoProceso")Long codigoProceso,
                                                                @Param("codigoRegional")Long codigoRegional);

    @Query(value="select * from wf_plantillas where codigo_proceso = :codigoProceso and codigo_sucursal= :codigoSucursal and genero= :genero " +
            "and codigo_estado_plantilla=1  and to_date(fecha_final,'YYYY-MM-DD') <= to_date(:fechaActual,'YYYY-MM-DD')",nativeQuery = true)
    public WfPlantillasEntity buscarPlantillaPorProcesoSucursalGenero(@Param("codigoProceso")Long codigoProceso,
                                                                      @Param("codigoSucursal")Long codigoSucursal,
                                                                      @Param("genero")String genero,
                                                                      @Param("fechaActual") String fechaActual);

    @Query(value="select * from wf_plantillas where codigo_proceso = :codigoProceso and codigo_marca= :codigoMarca and genero= :genero " +
            "and codigo_estado_plantilla=1  and to_date(fecha_final,'YYYY-MM-DD') <= to_date(:fechaActual,'YYYY-MM-DD')",nativeQuery = true)
    public WfPlantillasEntity buscarPlantillaPorProcesoMarcaGenero(@Param("codigoProceso")Long codigoProceso,
                                                                   @Param("codigoMarca")String codigoMarca,
                                                                   @Param("genero")String genero,
                                                                   @Param("fechaActual") String fechaActual);

    @Query(value="select wfp.codigo,wfp.descripcion, wfp.fecha_inicial as fechaInicial, wfp.fecha_final as fechaFinal,wfp.codigo_regional as codigoRegional, " +
            "wfp.fecha_entrega as fechaEntrega,wfp.porcentaje_colaborador as porcentajeColaborador, wfp.porcentaje_empresa as porcentajeEmpresa," +
            " wfp.genero, wfp.pago_cuotas as pagoCuotas, wfp.entrega,wfp.porcentaje_tiempo as porcentajeTiempo, wfp.codigo_marca as codigoMarca, rhmm.descripcion as descripcionMarca, " +
            "wfp.plantilla_extraordinaria as plantillaExtraordinaria,wfp.nombre_usuario as nombreUsuario, wfp.codigo_sucursal as codigoSucursal, ads.nombre as nombreSucursal,\n" +
            "ade.codigo as codigoEmpresa, ade.campo4 as descripcionEmpresa, wfp.codigo_estado_plantilla as codigoEstadoPlantilla\n" +
            "from wf_plantillas wfp \n" +
            "left join ad_empresas ade\n" +
            "on wfp.codigo_empresa=ade.codigo\n" +
            "left join ad_sucursales ads\n" +
            "on wfp.codigo_sucursal= ads.codigo " +
            "left join rh_mapeo_marca rhmm\n " +
            "on wfp.codigo_marca=rhmm.codigo " +
            "where codigo_proceso = :codigoProceso and codigo_estado_plantilla=1 order by fecha_final desc ",nativeQuery = true)
    public Page<PlantillasResponse> buscarPlantillasPorProceso(@Param("codigoProceso")Long codigoProceso, Pageable pageable);


    @Query(value="select wfp.codigo,wfp.descripcion, wfp.fecha_inicial as fechaInicial, wfp.fecha_final as fechaFinal," +
            "wfp.fecha_entrega as fechaEntrega, wfp.codigo_estado_plantilla as codigoEstadoPlantilla\n" +
            "from wf_plantillas wfp \n" +
            "where codigo_proceso = :codigoPlantilla",nativeQuery = true)
    public PlantillasResponse buscarPlantillasPorCodigo(@Param("codigoPlantilla")Long codigoPlantilla);

    @Transactional
    @Modifying
    @Query(value="update wf_plantillas set plantilla_extraordinaria ='N' " +
            "where codigo = :codigoPlantilla",nativeQuery = true)
    public void actualizarPlantillaPorExt(@Param("codigoPlantilla")Long codigoPlantilla);
}
