package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfSolicitudesColaboradorEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.ResponseBandejaEntrada;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.SolicitudesColaboradorResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.SolicitudesPendientesRegistroResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.SolicitudesResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfSolicitudesColaboradorJpaRepository extends JpaRepository<WfSolicitudesColaboradorEntity,Long> {

    /*Utilizado para atencion de solicitudes de fideicomiso por fechas*/
    @Query(value="select p.identificacion as identificacion, p.primer_apellido  || ' ' ||p.segundo_apellido|| ' ' ||p.primer_nombre ||' '|| p.segundo_nombre as nombres,\n" +
            "            s.codigo,s.fecha_solicitud as fechaSolicitud,s.codigo_empresa as codigoEmpresa, s.fecha_atencion as fechaAtencion, s.fecha_entrega as fechaEntrega,s.comentario,le.descripcion as lugarEntrega,\n" +
            "            es.descripcion as estadoSolicitud,s.codigo_estado_solicitud as codigoEstadoSolicitud,s.valor_encaje as valorEncaje,s.terminos_condiciones as terminosCondiciones,\n" +
            "            s.codigo_centro_costos as codigoCentroCostos, rhcc.descripcion as descripcionCentroCostos, s.codigo_estado_celular as codigoEstadoCelular,\n" +
            "             wfec.descripcion as descripcionEstadoCelular, s.codigo_empleado as codigoEmpleado,s.nombre_usuario as nombreUsuario,\n" +
            "            s.total as total, s.cuota_solicitada as cuotaSolicitada, s.valor_cuota as valorCuota, s.tasa_interes as tasaInteres\n" +
            "            from wf_solicitudes_colaborador s\n" +
            "                inner join ab_personas p\n" +
            "                on s.codigo_empleado = p.codigo\n" +
            "                left join wf_lugares_entrega_solicitud le\n" +
            "                on s.codigo_lugar_entrega = le.codigo\n" +
            "                inner join rh_contratos rhc\n" +
            "                on rhc.empleado=s.codigo_empleado\n" +
            "                inner join wf_estados_solicitud es\n" +
            "                on es.codigo = s.codigo_estado_solicitud\n" +
            "                inner join rh_centros_costos rhcc\n" +
            "                on rhcc.codigo= rhc.centro_costo\n" +
            "                left join wf_estados_celular wfec\n" +
            "                on s.codigo_estado_celular=wfec.codigo \n" +
            "                where codigo_plantilla= :codigoPlantilla  \n" +
            "                and s.nuevo_aportante= :nuevoAportante \n" +
            "                and s.codigo_estado_solicitud in :estados \n" +
            "                and rhc.estado='A' \n" +
            "                and (p.identificacion = COALESCE(:identificacion, p.identificacion) and s.codigo_empresa = COALESCE(:codigoEmpresa, s.codigo_empresa)" +
            "                and s.codigo = COALESCE(:codigoSolicitud, s.codigo)) \n" +
            "                and (s.fecha_solicitud between to_date(:fechaDesde,'YYYY-MM-DD') and to_date(:fechaHasta,'YYYY-MM-DD'))\n" +
            "                and s.codigo_empleado in \n" +
            "                (\n" +
            "                 (select abp.codigo from rh_rol_nomina_sap rns inner join ab_personas abp on abp.identificacion=rns.identificacion where rns.supervisor_rh= COALESCE(:supervisorRh,rns.supervisor_rh))\n" +
            "                 union\n" +
            "                 (select abp.codigo from wf_detalle_asignacion wfda inner join ab_personas abp on abp.identificacion=wfda.identificacion inner join wf_asignacion_supervisor wfas on wfda.codigo_asignacion=wfas.codigo where wfas.supervisor_temporal= COALESCE(:supervisorRh,wfas.supervisor_temporal))\n" +
            "                )order by fecha_solicitud desc",nativeQuery = true)
    public Page<SolicitudesResponse> buscarSolictudesAtencionFechas(
            @Param("supervisorRh") String supervisorRh,
            @Param("codigoPlantilla") Long codigoPlantilla,
            @Param("codigoSolicitud") Long codigoSolicitud,
            @Param("identificacion") String identificacion,
            @Param("codigoEmpresa") Long codigoEmpresa,
            @Param("estados") List<Long> estados,
            @Param("nuevoAportante") String nuevoAportante,
            @Param("fechaDesde") String fechaDesde,
            @Param("fechaHasta") String fechaHasta,
            Pageable pageable);

    /*uTILIZADO*/
    @Query(value="select s.codigo,s.fecha_solicitud as fechaSolicitud,s.fecha_atencion as fechaAtencion,s.fecha_anulacion as fechaAnulacion," +
            "s.codigo_lugar_entrega as codigoLugarEntrega,wfle.descripcion as descripcionLugarEntrega, s.fecha_entrega as fechaEntrega, s.codigo_empleado as codigoEmpleado, " +
            "s.total, s.cuota_solicitada as cuotaSolicitada,s.valor_cuota as valorCuota, s.codigo_plantilla as codigoPlantilla,s.terminos_condiciones as terminosCondiciones, " +
            "s.comentario,s.notificacion,s.codigo_estado_solicitud as codigoEstadoSolicitud, s.nuevo_aportante as nuevoAportante, s.nombre_usuario as nombreUsuario,\n" +
            "e.descripcion as estadoSolicitud, s.codigo_estado_celular as codigoEstadoCelular, wfec.descripcion as descripcionEstadoCelular," +
            "wfp.fecha_inicial as fechaInicialPlantilla,wfp.fecha_final as fechaFinalPlantilla,wfp.codigo_estado_plantilla as codigoEstadoPlantilla " +
            "from wf_solicitudes_colaborador s\n" +
            "    inner join wf_estados_solicitud e\n" +
            "    on e.codigo = s.codigo_estado_solicitud " +
            "    left join wf_estados_celular wfec " +
            "    on s.codigo_estado_celular=wfec.codigo " +
            "    left join wf_lugares_entrega_solicitud wfle" +
            "    on s.codigo_lugar_entrega = wfle.codigo " +
            "    inner join wf_plantillas wfp\n" +
            "    on s.codigo_plantilla=wfp.codigo " +
            "where codigo_plantilla in (select codigo from wf_plantillas where codigo_proceso = :codigoProceso) " +
            "and codigo_empleado = :codigoEmpleado " +
            "and fecha_solicitud > to_date(:fechaIngresoColaborador, 'YYYY-MM-DD') " +
            "order by s.fecha_solicitud desc",nativeQuery = true)
    public Page<SolicitudesColaboradorResponse> listarSolPr(@Param("codigoProceso") Long codigoProceso,
                                                            @Param("codigoEmpleado") Long codigoEmpleado,
                                                            @Param("fechaIngresoColaborador") String fechaIngresoColaborador, Pageable pageable);

    /**
     * Obtener el ultimo registro de la tabla  wf_plantilla
     * @return
     */
    @Query(value="select max(codigo) from wf_solicitudes_colaborador",nativeQuery = true)
    public Long buscarUltimoRegistro();

    /*UTILIZADO*/
    @Query(value="select * from wf_solicitudes_colaborador where codigo_plantilla= :codigo_plantilla and codigo_empleado= :codigo_empleado ",nativeQuery = true)
    public List<WfSolicitudesColaboradorEntity> buscarSolicitudesPlantillaEmpleado(@Param("codigo_plantilla") Long codigoPlantilla,@Param("codigo_empleado") Long codigoEmpleado);


    @Query(value="select pl.codigo_proceso as codigoProceso, pr.descripcion as nombreProceso,sc.fecha_solicitud as fechaSolicitud, sc.fecha_atencion as fechaAtencion, sc.total as valor,sc.codigo_estado_solicitud as codigoEstadoSolicitud,\n" +
            "es.descripcion as estadoSolicitud\n" +
            "from wf_solicitudes_colaborador sc \n" +
            "inner join wf_plantillas pl\n" +
            "on sc.codigo_plantilla= pl.codigo\n" +
            "inner join wf_procesos pr\n" +
            "on pl.codigo_proceso= pr.codigo\n" +
            "inner join wf_estados_solicitud es\n" +
            "on sc.codigo_estado_solicitud= es.codigo\n" +
            "where sc.codigo_empleado = :codigo_empleado and pl.codigo_proceso= :procesoAhorro and sc.codigo_estado_solicitud not in :estadosAhorro union\n" +
            "select pl.codigo_proceso as codigoProceso,pr.descripcion as nombreProceso,sc.fecha_solicitud as fechaSolicitud, sc.fecha_atencion as fechaAtencion, sc.total as valor,sc.codigo_estado_solicitud as codigoEstadoSolicitud,\n" +
            "es.descripcion as estadoSolicitud\n" +
            "from wf_solicitudes_colaborador sc \n" +
            "inner join wf_plantillas pl\n" +
            "on sc.codigo_plantilla= pl.codigo\n" +
            "inner join wf_procesos pr\n" +
            "on pl.codigo_proceso= pr.codigo\n" +
            "inner join wf_estados_solicitud es\n" +
            "on sc.codigo_estado_solicitud= es.codigo\n" +
            "where sc.codigo_empleado = :codigo_empleado and pl.codigo_proceso= :procesoRetiro and sc.codigo_estado_solicitud not in :estadosRetiro union\n" +
            "select pl.codigo_proceso as codigoProceso,pr.descripcion as nombreProceso,sc.fecha_solicitud as fechaSolicitud, sc.fecha_atencion as fechaAtencion,sc.total as valor,sc.codigo_estado_solicitud as codigoEstadoSolicitud,\n" +
            "es.descripcion as estadoSolicitud\n" +
            "from wf_solicitudes_colaborador sc \n" +
            "inner join wf_plantillas pl\n" +
            "on sc.codigo_plantilla= pl.codigo\n" +
            "inner join wf_procesos pr\n" +
            "on pl.codigo_proceso= pr.codigo\n" +
            "inner join wf_estados_solicitud es\n" +
            "on sc.codigo_estado_solicitud= es.codigo\n" +
            "where sc.codigo_empleado = :codigo_empleado and pl.codigo_proceso= :procesoPrestamo and sc.codigo_estado_solicitud not in :estadosPrestamos ",nativeQuery = true)
    public List<SolicitudesPendientesRegistroResponse> buscarSolicitudesPendientes(
            @Param("procesoAhorro") Long procesoAhorro,
            @Param("procesoRetiro") Long procesoRetiro,
            @Param("procesoPrestamo") Long procesoPrestamo,
            @Param("codigo_empleado") Long codigo_empleado,
            @Param("estadosAhorro") List<Long> estadosAhorro,
            @Param("estadosRetiro") List<Long> estadosRetiro,
            @Param("estadosPrestamos") List<Long> estadosPrestamos);

    @Query(value="select sc.fecha_solicitud as fechaSolicitud,sc.codigo, pl.descripcion as descripcionProceso, sc.nuevo_aportante as nuevoAportante, " +
            "pl.codigo_proceso as codigoProceso,es.descripcion as estadoSolicitud,sc.comentario,sc.notificacion," +
            "arch.cantidadArchivos \n" +
            "from wf_solicitudes_colaborador sc \n" +
            "inner join wf_plantillas pl\n" +
            "on pl.codigo=sc.codigo_plantilla\n" +
            "inner join wf_estados_solicitud es\n" +
            "on es.codigo=sc.codigo_estado_solicitud\n" +
            " left join (select wfas.codigo_solicitud_colaborador, count(wfas.codigo)  as cantidadArchivos  from wf_archivos_solicitud wfas  group by codigo_solicitud_colaborador) arch\n" +
            " on arch.codigo_solicitud_colaborador=sc.codigo " +
            "where sc.codigo_empleado = :codigo_empleado and pl.codigo_proceso  in :codigo_proceso order by fecha_solicitud desc",nativeQuery = true)
    public Page<ResponseBandejaEntrada> listarSolicitudesBandejaEntrada(@Param("codigo_empleado") Long codigo_empleado, @Param("codigo_proceso") List<Long> codigosProceso, Pageable pageable);

    @Query(value="select wfsol.* from  wf_solicitudes_colaborador wfsol  " +
            "inner join wf_solicitudes_colaborador_det scdet " +
            "on wfsol.codigo=scdet.codigo_solicitud_colaborador  " +
            "where numero_celular= :numeroCelular \n" +
            "and codigo_estado_solicitud in (1,2)",nativeQuery = true)
    public WfSolicitudesColaboradorEntity consultarSolicitudPorNumeroCelular( @Param("numeroCelular") String numeroCelular);


    @Query(value="select abp.codigo as codigoEmpleado,abp.primer_apellido  || ' ' ||abp.segundo_apellido|| ' ' ||abp.primer_nombre ||' '|| abp.segundo_nombre as nombreUsuario,\n" +
            "            abp.identificacion,s.codigo,rhcc.descripcion,wfp.codigo_proceso as codigoProceso,pr.descripcion as descripcionProceso,\n" +
            "            s.fecha_solicitud as fechaSolicitud,abp.identificacion,\n" +
            "                        s.fecha_atencion as fechaAtencion,\n" +
            "                        s.fecha_anulacion as fechaAnulacion,\n" +
            "                        s.fecha_entrega as fechaEntrega,\n" +
            "                        s.codigo_lugar_entrega as codigoLugarEntrega,\n" +
            "                        s.codigo_empresa as codigoEmpresa,\n" +
            "                        s.tasa_interes as tasaInteres,\n" +
            "                        s.valor_encaje as valorEncaje,\n" +
            "                        ade.campo4 as descripcionEmpresa,\n" +
            "                        pf.descripcion as descripcionMotivoPrestamo,\n" +
            "                        wfle.descripcion as descripcionLugarEntrega,\n" +
            "                        s.codigo_empleado as codigoEmpleado,\n" +
            "                        s.total,\n" +
            "                        s.cuota_solicitada as cuotaSolicitada,\n" +
            "                        s.valor_cuota as valorCuota,\n" +
            "                        s.codigo_plantilla as codigoPlantilla,\n" +
            "                        s.terminos_condiciones as terminosCondiciones,\n" +
            "                        s.comentario,\n" +
            "                        s.codigo_estado_solicitud as codigoEstadoSolicitud,\n" +
            "                        e.descripcion as estadoSolicitud,\n" +
            "                        s.codigo_estado_celular as codigoEstadoCelular,\n" +
            "                        wfec.descripcion as descripcionEstadoCelular,\n" +
            "                        wfp.descripcion as descripcionPlantilla \n" +
            "                        from wf_solicitudes_colaborador s\n" +
            "                        inner join ab_personas abp\n" +
            "                        on abp.codigo=s.codigo_empleado\n" +
            "                        inner join wf_estados_solicitud e\n" +
            "                        on e.codigo = s.codigo_estado_solicitud \n" +
            "                        left join wf_estados_celular wfec\n" +
            "                        on s.codigo_estado_celular=wfec.codigo\n" +
            "                        left join wf_lugares_entrega_solicitud wfle\n" +
            "                        on s.codigo_lugar_entrega = wfle.codigo\n" +
            "                        inner join wf_plantillas wfp                       \n" +
            "                        on s.codigo_plantilla=wfp.codigo\n" +
            "                        left join ad_empresas ade \n" +
            "                        on s.codigo_empresa=ade.codigo\n" +
            "                        left join wf_tipos_prestamos tp\n" +
            "                        on tp.codigo_producto=s.codigo_motivo_prestamo\n" +
            "                        left join wf_productos_fid pf\n" +
            "                        on pf.codigo=tp.codigo_producto\n" +
            "                        left join rh_centros_costos rhcc \n " +
            "                        on s.codigo_centro_costos = rhcc.codigo" +
            "                        inner join wf_procesos pr" +
            "                        on pr.codigo=wfp.codigo_proceso " +
            "                        where codigo_plantilla in (select codigo from wf_plantillas wfp where wfp.codigo_proceso = COALESCE(:codigoProceso,wfp.codigo_proceso))\n" +
            "                        and abp.identificacion = COALESCE(:identificacion,abp.identificacion)\n" +
            "                        and s.codigo = COALESCE(:codigoSolicitud,s.codigo)\n" +
            "                        order by s.fecha_solicitud desc",nativeQuery = true)
    public List<SolicitudesColaboradorResponse> buscarSolicitudesPorFiltros( @Param("codigoProceso") Long codigoProceso,
                                                                             @Param("codigoSolicitud") Long codigoSolicitud,
                                                                             @Param("identificacion") String identificacion);
}
