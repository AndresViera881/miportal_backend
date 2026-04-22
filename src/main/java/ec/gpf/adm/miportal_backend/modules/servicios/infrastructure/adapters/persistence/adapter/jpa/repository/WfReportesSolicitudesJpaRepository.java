package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.*;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfSolicitudesColaboradorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfReportesSolicitudesJpaRepository extends JpaRepository<WfSolicitudesColaboradorEntity,Long> {
    /**
     * Reporte de solicitudes fideicomiso por estado.
     * @param fecha_desde
     * @return
     */
    @Query(value="select s.codigo, e.campo4 as empresa, s.codigo_empleado as codigoEmpleado, s.nombre_usuario as nombreUsuario,\n" +
            "            wfl.descripcion as lugarEntrega,rhcc.descripcion as centroCostos,rns.des_emp as empresa,\n" +
            "            s.total, s.fecha_atencion as fechaAtencion, s.fecha_solicitud as fechaSolicitud, s.fecha_entrega as fechaEntrega, \n" +
            "            a.identificacion, a.primer_apellido || ' ' ||a.segundo_apellido|| ' ' ||a.primer_nombre ||' '|| a.segundo_nombre as nombres,\n" +
            "            s.terminos_condiciones as terminosCondiciones, null as totalMovimientos \n" +
            "            from wf_solicitudes_colaborador s\n" +
            "                inner join ab_personas a\n" +
            "                on  s.codigo_empleado = a.codigo \n" +
            "                left join wf_lugares_entrega_solicitud wfl \n" +
            "                on  s.codigo_lugar_entrega = wfl.codigo\n" +
            "                left join rh_centros_costos rhcc \n" +
            "                on s.codigo_centro_costos = rhcc.codigo \n" +
            "                inner join ad_empresas e \n" +
            "                on s.codigo_empresa = e.codigo\n" +
            "                inner join rh_rol_nomina_sap rns\n" +
            "                on a.identificacion=rns.identificacion\n" +
            "                where s.codigo_plantilla= :codigo_plantilla\n" +
            "                and s.codigo_estado_solicitud = :codigo_estado_solicitud\n" +
            "                and (\n" +
            "                (s.fecha_atencion between to_date(:fecha_desde,'YYYY-MM-DD') and to_date(:fecha_hasta,'YYYY-MM-DD') and 1= :validacionFechaAtencion) or\n" +
            "                (s.fecha_solicitud between to_date(:fecha_desde,'YYYY-MM-DD') and to_date(:fecha_hasta,'YYYY-MM-DD')and 1= :validacionFechaSolicitud)\n" +
            "                )\n" +
            "                and rns.fec_carga_nomina=(select max(fec_carga_nomina) from rh_rol_nomina_sap where identificacion=  a.identificacion)\n" +
            "                order by nombres",nativeQuery = true)
    public List<ReporteGeneralSolicitudesResponse> buscarSolicitudesPorEstado(@Param("fecha_desde") String fecha_desde,
                                                                              @Param("fecha_hasta") String fecha_hasta,
                                                                              @Param("codigo_estado_solicitud") Long codigo_estado_solicitud,
                                                                              @Param("codigo_plantilla") Long codigo_plantilla,
                                                                              @Param("validacionFechaAtencion") int validacionFechaAtencion,
                                                                              @Param("validacionFechaSolicitud") int validacionFechaSolicitud);


    /**
     * Reporte de solicitudes beneficios por estado.
     * @param fecha_desde
     * @return
     */
    @Query(value="select s.codigo, e.campo4 as empresa, s.codigo_empleado as codigoEmpleado, s.nombre_usuario as nombreUsuario," +
            "wfl.descripcion as lugarEntrega,rhcc.descripcion as centroCostos,rns.des_emp as empresa,\n" +
            "s.total, s.valor_cuota as valorCuota, s.cuota_solicitada as cuotaSolicitada, s.fecha_atencion as fechaAtencion, s.fecha_solicitud as fechaSolicitud, s.fecha_entrega as fechaEntrega, " +
            "a.identificacion, a.primer_apellido || ' ' ||a.segundo_apellido|| ' ' ||a.primer_nombre ||' '|| a.segundo_nombre as nombres," +
            "s.terminos_condiciones as terminosCondiciones, null as totalMovimientos\n" +
            "from wf_solicitudes_colaborador s\n" +
            "    inner join ab_personas a\n" +
            "    on  s.codigo_empleado = a.codigo " +
            "    left join wf_lugares_entrega_solicitud wfl " +
            "    on  s.codigo_lugar_entrega = wfl.codigo" +
            "    left join rh_centros_costos rhcc " +
            "    on s.codigo_centro_costos = rhcc.codigo " +
            "    inner join ad_empresas e \n" +
            "    on s.codigo_empresa = e.codigo\n" +
            "    inner join rh_rol_nomina_sap rns\n" +
            "    on a.identificacion=rns.identificacion\n" +
            "    where s.codigo_plantilla= :codigo_plantilla \n  " +
            "    and s.codigo_estado_solicitud = :codigo_estado_solicitud\n" +
            "    and (\n" +
            "    (s.fecha_atencion between to_date(:fecha_desde,'YYYY-MM-DD') and to_date(:fecha_hasta,'YYYY-MM-DD') and 1=:validacionFechaAtencion) or\n" +
            "    (s.fecha_solicitud between to_date(:fecha_desde,'YY -MM-DD') and to_date(:fecha_hasta,'YYYY-MM-DD')and 1=:validacionFechaSolicitud)\n" +
            "    ) " +
            "    and rns.fec_carga_nomina=(select max(fec_carga_nomina) from rh_rol_nomina_sap where identificacion=  a.identificacion)\n" +
            "    order by nombres",nativeQuery = true)
    public List<ReporteGeneralSolicitudesResponse> buscarSolicitudesBeneficiosPorEstado(@Param("fecha_desde") String fecha_desde,
                                                                                        @Param("fecha_hasta") String fecha_hasta,
                                                                                        @Param("codigo_estado_solicitud") Long codigo_estado_solicitud,
                                                                                        @Param("codigo_plantilla") Long codigo_plantilla,
                                                                                        @Param("validacionFechaAtencion") int validacionFechaAtencion,
                                                                                        @Param("validacionFechaSolicitud") int validacionFechaSolicitud);



    /**
     * Reporte de solicitudes ahorros atendidas por estado.
     * @param fechaDesde
     * @return
     */
    @Query(value="select s.codigo,s.codigo_empresa as codigoEmpresa,rns.des_emp as empresa, s.codigo_empleado as codigoEmpleado,rns.id_sap as idEmpleado, s.nombre_usuario as nombreUsuario,\n" +
            " a.identificacion, a.primer_apellido || ' ' ||a.segundo_apellido|| ' ' ||a.primer_nombre ||' '|| a.segundo_nombre as nombres,\n" +
            "                       rhcc.cpvar_1 as centroCostosJde,s.codigo_centro_costos as codigoCentroCostos, rhcc.descripcion as centroCostos,\n" +
            "                        a.tipo_persona as tipoPersona,a.tipo_identificacion as tipoIdentificacion,                       \n" +
            "                        s.total, s.fecha_atencion as fechaAtencion, s.fecha_solicitud as fechaSolicitud, s.fecha_entrega as fechaEntrega,\n" +
            "                        s.terminos_condiciones as terminosCondiciones,(SELECT COUNT(CODIGO) FROM WF_MOVIMIENTOS_FIDEICOMISO WFM WHERE WFM.CODIGO_PERSONA=S.CODIGO_EMPLEADO) totalMovimientos \n" +
            "                        from wf_solicitudes_colaborador s\n" +
            "                            inner join ab_personas a\n" +
            "                            on  s.codigo_empleado = a.codigo\n" +
            "                            left join rh_centros_costos rhcc\n" +
            "                            on s.codigo_centro_costos = rhcc.codigo\n" +
            "                            inner join ad_empresas e\n" +
            "                            on s.codigo_empresa = e.codigo\n" +
            "                            inner join rh_rol_nomina_sap rns\n" +
            "                            on a.identificacion=rns.identificacion\n" +
            "                            where s.codigo_plantilla= :codigoPlantilla\n" +
            "                            and s.codigo_estado_solicitud = :codigoEstadoSolicitud \n" +
            "                            and (s.fecha_atencion between to_date(:fechaDesde,'YYYY-MM-DD') and to_date(:fechaHasta,'YYYY-MM-DD')) " +
            "and rns.fec_carga_nomina=(select max(fec_carga_nomina) from rh_rol_nomina_sap where identificacion=  a.identificacion) " +
            "order by nombres",nativeQuery = true)
    public List<ReporteGeneralSolicitudesResponse> reporteSolicitudesAhorroAtendidas(@Param("fechaDesde") String fechaDesde,
                                                                                     @Param("fechaHasta") String fechaHasta,
                                                                                     @Param("codigoEstadoSolicitud") Long codigoEstadoSolicitud,
                                                                                     @Param("codigoPlantilla") Long codigoPlantilla);

    /**
     * Reporte de ARCHIVO EXCEL PAGARÉ  (préstamos).
     */
    @Query(value="select p.identificacion as identificacion, p.primer_apellido  || ' ' ||p.segundo_apellido|| ' ' ||p.primer_nombre ||' '|| p.segundo_nombre as nombres,\n" +
            "rh.cuenta as numeroCuenta,rns.banco as banco, rns.tipo_cuenta as tipoCuenta, rns.num_cuenta as numeroCuenta,s.tasa_interes as tasaInteres,\n" +
            "s.total,s.cuota_solicitada as plazo, s.codigo as numeroPagare \n" +
            "from wf_solicitudes_colaborador s \n" +
            "    inner join ab_personas p\n" +
            "    on p.codigo = s.codigo_empleado\n" +
            "    inner join rh_contratos rh \n" +
            "    on p.codigo = rh.empleado and rh.estado='A'\n" +
            "    inner join rh_rol_nomina_sap rns\n" +
            "    on p.identificacion=rns.identificacion" +
            "    where s.codigo_plantilla= :codigo_plantilla \n" +
            "    and s.codigo_estado_solicitud = :codigo_estado_solicitud \n"+
            "    and s.fecha_atencion between to_date(:fecha_desde,'YYYY-MM-DD') and to_date(:fecha_hasta,'YYYY-MM-DD')" +
            "    and rns.fec_carga_nomina=(select max(fec_carga_nomina) from rh_rol_nomina_sap where identificacion=  p.identificacion)" +
            "    order by nombres",nativeQuery = true)
    public List<ArchivoExcelPagareResponse> reporteArchivoExcelPagare(@Param("codigo_plantilla") Long codigo_plantilla,
                                                                      @Param("fecha_desde") String fecha_desde,
                                                                      @Param("fecha_hasta") String fecha_hasta,
                                                                      @Param("codigo_estado_solicitud") Long codigo_estado_solicitud);


    @Query(value="select p.codigo,p.identificacion,\n" +
            "            p.primer_apellido  || ' ' ||p.segundo_apellido|| ' ' ||p.primer_nombre ||' '|| p.segundo_nombre as nombres,\n" +
            "            c.empresa as codigoEmpresa, rns.des_emp as nombreEmpresa,cb.numero_cuenta as numeroCuentaEmpresa,\n" +
            "            adb.nombre as nombreBanco\n" +
            "            from ab_personas p\n" +
            "            inner join (select empleado, empresa from rh_contratos rh where fecha_Salida = " +
            "               (select max(fecha_salida) from rh_contratos rh2 where rh2.empleado=rh.empleado  ) " +
            "            or fecha_Salida is null) c on\n" +
            "            p.codigo=c.empleado\n" +
            "            inner join ad_empresas emp on\n" +
            "            c.empresa=emp.codigo\n" +
            "            inner join wf_cuentas_bancarias cb on\n" +
            "            cb.codigo_empresa = emp.codigo \n" +
            "            inner join ad_bancos adb on\n" +
            "            adb.codigo = cb.codigo_banco\n" +
            "            inner join rh_rol_nomina_sap rns\n" +
            "            on rns.identificacion = p.identificacion" +
            "            where p.identificacion in :identificaciones\n" +
            "            and rns.fec_carga_nomina=(select max(fec_carga_nomina) from rh_rol_nomina_sap where identificacion=  p.identificacion) " +
            "            order by emp.campo4",nativeQuery = true)
    public List<DevolucionAhorrosResponse> reporteDevolucionAhorros(@Param("identificaciones") List<String> identificaciones);


    @Query(value="select distinct s.codigo as codigoSolicitud,emp.campo4 as empresa, " +
            "s.total as monto, s.fecha_solicitud as fechaSolicitud," +
            "s.fecha_atencion as fechaAtencion, " +
            "a.identificacion as identificacion, " +
            "a.tipo_persona as tipoPersona, " +
            "a.tipo_identificacion as tipoIdentificacion, " +
            "a.primer_apellido || ' ' ||a.segundo_apellido|| ' ' ||a.primer_nombre ||' '|| a.segundo_nombre as nombres,\n" +
            "cn.primer_apellido || ' ' ||cn.segundo_apellido|| ' ' ||cn.primer_nombre ||' '|| cn.segundo_nombre as nombreCarga," +
            "i.descripcion as descripcion, s.terminos_condiciones as terminosCondiciones \n" +
            "from wf_solicitudes_colaborador s\n" +
            "    inner join ab_personas a\n" +
            "    on  s.codigo_empleado = a.codigo\n" +
            "    inner join ad_empresas emp\n" +
            "    on  s.codigo_empresa = emp.codigo\n" +
            "    left join ab_cargas_nomina cn on\n" +
            "    a.codigo = cn.persona and cn.carga='S'\n" +
            "    inner join wf_solicitudes_colaborador_det sd\n" +
            "    on s.codigo=sd.codigo_solicitud_colaborador\n" +
            "    inner join wf_items i\n" +
            "    on i.codigo=sd.codigo_item\n" +
            "    where s.codigo_plantilla= :codigo_plantilla \n" +
            "    and s.codigo_estado_solicitud = :codigo_estado_solicitud\n" +
            "    and sd.cantidad_solicitada=1 and \n" +
            "    s.fecha_atencion between to_date(:fecha_desde,'YYYY-MM-DD') and to_date(:fecha_hasta,'YYYY-MM-DD') " +
            "    order by nombres ",nativeQuery = true)
    public List<ReportePlanDentalResponse> reporteSolicitudesAtendidasPlanDental(@Param("codigo_plantilla") Long codigo_plantilla,
                                                                                 @Param("fecha_desde") String fecha_desde,
                                                                                 @Param("fecha_hasta") String fecha_hasta,
                                                                                 @Param("codigo_estado_solicitud") Long codigo_estado_solicitud);



    @Query(value="select p.identificacion as identificacion, p.primer_apellido  || ' ' ||p.segundo_apellido|| ' ' ||p.primer_nombre ||' '|| p.segundo_nombre as nombreEmpleado,\n" +
            " rns.des_emp as empresa,rns.banco as banco, rns.tipo_cuenta as tipoCuenta, rns.num_cuenta as numeroCuenta,\n" +
            " s.total as total\n" +
            " from wf_solicitudes_colaborador s\n" +
            " inner join ab_personas p\n" +
            " on p.codigo = s.codigo_empleado\n" +
            " inner join rh_contratos rh\n" +
            " on p.codigo = rh.empleado and rh.estado='A'\n" +
            " inner join rh_rol_nomina_sap rns\n" +
            " on p.identificacion=rns.identificacion\n" +
            " where s.codigo_plantilla= :codigo_plantilla\n" +
            " and s.codigo_estado_solicitud = 2\n" +
            " and s.fecha_atencion between to_date(:fecha_desde,'YYYY-MM-DD') and to_date(:fecha_hasta,'YYYY-MM-DD')and\n" +
            " rns.fec_carga_nomina=(select max(fec_carga_nomina) from rh_rol_nomina_sap where identificacion=  p.identificacion)\n" +
            " order by nombreEmpleado",nativeQuery = true)
    public List<ReporteRetirosParcialesResponse> reporteRetirosParciales(@Param("codigo_plantilla") Long codigo_plantilla,
                                                                         @Param("fecha_desde") String fecha_desde,
                                                                         @Param("fecha_hasta") String fecha_hasta);


    @Query(value="select p.identificacion as identificacion,s.codigo as codigo,s.cuota_solicitada as numeroCuotas, s.total as monto, s.tasa_interes as tasaInteres,\n" +
            " p.primer_apellido  || ' ' ||p.segundo_apellido|| ' ' ||p.primer_nombre ||' '|| p.segundo_nombre as nombres,rns.des_emp as empresa,\n" +
            "                    tb.numero_cuota as cuota, tb.fecha_cuota as fechaCuota, tb.capital as capital, tb.alicuota as alicuota,\n" +
            "                    tb.interes as interes, tb.amortizacion as amortizacion, tb.valor_actual as valor, tb.porcentaje_mensual as porcentaje\n" +
            "                    from wf_solicitudes_colaborador s\n" +
            "                    inner join ab_personas p on\n" +
            "                    s.codigo_empleado=p.codigo\n" +
            "                    inner join wf_tablas_amortizacion tb\n" +
            "                    on s.codigo = tb.codigo_solicitud_colaborador\n" +
            "                    inner join rh_rol_nomina_sap rns\n" +
            "                    on p.identificacion=rns.identificacion\n" +
            "                    where s.codigo_plantilla= :codigo_plantilla\n" +
            "                    and s.codigo_estado_solicitud = 2\n" +
            "                    and s.fecha_atencion between to_date(:fecha_desde,'YYYY-MM-DD') and to_date(:fecha_hasta,'YYYY-MM-DD')\n" +
            "                    and  rns.fec_carga_nomina=(select max(fec_carga_nomina) from rh_rol_nomina_sap where identificacion=  p.identificacion)\n" +
            "            order by cuota",nativeQuery = true)
    public List<ReporteTblAmortizacionResponse> reporteTablasAmortizacion(@Param("codigo_plantilla") Long codigo_plantilla,
                                                                          @Param("fecha_desde") String fecha_desde,
                                                                          @Param("fecha_hasta") String fecha_hasta);


    @Query(value="select distinct p.primer_apellido  || ' ' ||p.segundo_apellido|| ' ' ||p.primer_nombre ||' '|| p.segundo_nombre as nombres,\n" +
            "p.identificacion as identificacion,e.campo4 as nombreEmpresa,ciu.nombre as ciudad, i.descripcion as tipoPlan,\n" +
            "rpd.estado, rpd.valor_actual as valor, rpd.fecha_inicio as fechaInicio, rpd.fecha_fin as fechaFin, " +
            "cn.primer_apellido || ' ' ||cn.segundo_apellido|| ' ' ||cn.primer_nombre ||' '|| cn.segundo_nombre as nombreCarga\n" +
            "from wf_registros_plan_dental rpd\n" +
            "inner join ab_personas p\n" +
            "on rpd.codigo_persona=p.codigo " +
            "left join ab_direcciones dir\n" +
            "on dir.persona = rpd.codigo_persona and dir.tipo=1\n" +
            "left join ad_ciudades ciu\n" +
            "on dir.ciudad = ciu.codigo\n" +
            "inner join rh_contratos rhc\n" +
            "on rhc.empleado= rpd.codigo_persona and rhc.estado='A'\n" +
            "inner join ad_empresas e\n" +
            "on rhc.empresa = e.codigo\n" +
            "inner join wf_items i \n" +
            "on i.codigo = rpd.codigo_tipo_plan " +
            "left join ab_cargas_nomina cn \n" +
            "on p.codigo = cn.persona and cn.carga='S'\n" +
            "where rpd.estado='A'" +
            " order by nombres",nativeQuery = true)
    public List<AfiliadosActivosPlanDentalResponse> reporteAfiliadosActivosPD();

    @Query(value="select s.codigo as codigo,p.identificacion as identificacion, p.primer_apellido  || ' ' ||p.segundo_apellido|| ' ' ||p.primer_nombre ||' '|| p.segundo_nombre as nombreEmpleado,"+
            "rhcc.descripcion as centroCosto,le.descripcion as lugarEntrega, sdet.codigo_item as codigoItem,"+
            "i.descripcion as item,sdet.cantidad_solicitada as cantidadSolicitada, s.terminos_condiciones as terminosCondiciones "+
            "from wf_solicitudes_colaborador s "+
            "inner join ab_personas p "+
            "on p.codigo = s.codigo_empleado "+
            "inner join rh_contratos rh "+
            "on p.codigo = rh.empleado and rh.estado='A' "+
            "left join rh_centros_costos rhcc "+
            "on s.codigo_centro_costos = rhcc.codigo "+
            "left join wf_lugares_entrega_solicitud le "+
            "on s.codigo_lugar_entrega = le.codigo "+
            "inner join wf_solicitudes_colaborador_det sdet "+
            "on sdet.codigo_solicitud_colaborador=s.codigo "+
            "inner join wf_items i "+
            "on sdet.codigo_item=i.codigo "+
            "where s.codigo_plantilla= :codigoPlantilla "+
            "and s.codigo_estado_solicitud = :codigoEstadoSolicitud and "+
            "((s.fecha_atencion between to_date(:fechaDesde,'YYYY-MM-DD') and to_date(:fechaHasta,'YYYY-MM-DD') and 1=:validacionFechaAtencion) or" +
            "(s.fecha_solicitud between to_date(:fechaDesde,'YYYY-MM-DD') and to_date(:fechaHasta,'YYYY-MM-DD')and 1=:validacionFechaSolicitud)) order by nombreEmpleado",nativeQuery = true)
    public List<DetalleViveresResponse>reporteDetallevIveres(@Param("fechaDesde") String fechaDesde,
                                                             @Param("fechaHasta") String fechaHasta,
                                                             @Param("codigoEstadoSolicitud") Long codigoEstadoSolicitud,
                                                             @Param("codigoPlantilla") Long codigoPlantilla,
                                                             @Param("validacionFechaAtencion") int validacionFechaAtencion,
                                                             @Param("validacionFechaSolicitud") int validacionFechaSolicitud);



    @Query(value="select s.codigo as codigo,s.fecha_solicitud as fechaSolicitud, p.identificacion as identificacion, \n" +
            "            p.primer_apellido  || ' ' ||p.segundo_apellido|| ' ' ||p.primer_nombre ||' '|| p.segundo_nombre as nombres,\n" +
            "                        le.descripcion as lugarEntrega,rhcc.descripcion as centroCosto,wfti.codigo_jde as codigoJde,\n" +
            "                        i.descripcion as item, wfc.descripcion as color, wft.descripcion as talla,sdet.cantidad_solicitada as cant\n" +
            "                        from wf_solicitudes_colaborador s\n" +
            "                        inner join ab_personas p\n" +
            "                        on p.codigo = s.codigo_empleado\n" +
            "                        left join wf_lugares_entrega_solicitud le\n" +
            "                        on le.codigo =s.codigo_lugar_entrega\n" +
            "                        inner join wf_solicitudes_colaborador_det sdet\n" +
            "                        on sdet.codigo_solicitud_colaborador=s.codigo\n" +
            "                        inner join wf_colores wfc\n" +
            "                        on sdet.codigo_color=wfc.codigo\n" +
            "                        inner join wf_tallas wft\n" +
            "                        on sdet.codigo_talla=wft.codigo\n" +
            "                        inner join wf_items i\n" +
            "                        on sdet.codigo_item=i.codigo\n" +
            "                        left join rh_centros_costos rhcc\n" +
            "                        on s.codigo_centro_costos =rhcc.codigo\n" +
            "                        inner join wf_tallas_item wfti\n" +
            "                        on sdet.codigo_item =wfti.codigo_item and sdet.codigo_talla=wfti.codigo_talla\n" +
            "                        where s.codigo_plantilla= :codigoPlantilla\n" +
            "                        and s.codigo_estado_solicitud = :codigoEstadoSolicitud  \n" +
            "                        and ((s.fecha_atencion between to_date(:fechaDesde,'YYYY-MM-DD') and to_date(:fechaHasta,'YYYY-MM-DD') and 1=:validacionFechaAtencion) or\n" +
            "                        (s.fecha_solicitud between to_date(:fechaDesde,'YYYY-MM-DD') and to_date(:fechaHasta,'YYYY-MM-DD')and 1=:validacionFechaSolicitud))\n" +
            "            order by nombres",nativeQuery = true)
    public List<DetalleUniformesResponse>reporteUniformes(@Param("codigoPlantilla") Long codigoPlantilla,
                                                          @Param("codigoEstadoSolicitud") Long codigoEstadoSolicitud,
                                                          @Param("fechaDesde") String fechaDesde,
                                                          @Param("fechaHasta") String fechaHasta,
                                                          @Param("validacionFechaAtencion") int validacionFechaAtencion,
                                                          @Param("validacionFechaSolicitud") int validacionFechaSolicitud);


    @Query(value="select wfc.codigo_empleado as codigoEmpleado,abp.identificacion as identificacion,wfc.total as montoTotal ,wfc.cuota_solicitada as cuotaSolicitada,\n" +
            "            wfc.valor_cuota as valorCuota,wfc.fecha_acreditacion as fechaAcreditacion,ads.codigo as codigoSucursal,\n" +
            "            wfc.codigo_empresa as codigoEmpresa, wfc.codigo_centro_costos as codigoCentroCostos,rhcc.instalacion as instalacion, ads.nombre as nombreSucursal,\n" +
            "            (select sum(alicuota) from wf_tablas_amortizacion wft where wft.codigo_solicitud_colaborador=wfc.codigo) as montoTotalInteres\n" +
            "            from wf_solicitudes_colaborador wfc\n" +
            "            inner join ab_personas abp\n" +
            "            on wfc.codigo_empleado=abp.codigo\n" +
            "            inner join rh_centros_costos rhcc\n" +
            "            on rhcc.codigo=wfc.codigo_centro_costos\n" +
            "            inner join ad_sucursales ads\n" +
            "            on ads.instala_rrhh=rhcc.instalacion and wfc.codigo_empresa=ads.empresa\n" +
            "            where codigo_estado_solicitud= :codigo_estado_solicitud\n" +
            "            and codigo_plantilla= :codigo_plantilla\n" +
            "            and fecha_solicitud between to_date(:fecha_desde,'YYYY-MM-DD') and to_date(:fecha_hasta,'YYYY-MM-DD')\n" +
            "            order by ads.nombre",nativeQuery = true)
    public List<PrestamosConsolidadosResponse> reportePrestamosConsolidados(@Param("codigo_plantilla") Long codigo_plantilla,
                                                                            @Param("fecha_desde") String fecha_desde,
                                                                            @Param("fecha_hasta") String fecha_hasta,
                                                                            @Param("codigo_estado_solicitud") Long codigo_estado_solicitud);




    @Query(value="select wfsc.codigo as codigoSolicitud,wfsc.fecha_solicitud as fechaSolicitud, wfsc.fecha_atencion as fechaAtencion,wfsc.terminos_condiciones as terminosCondiciones,\n" +
            "abp.identificacion as identificacion, abp.primer_apellido || ' ' ||abp.segundo_apellido|| ' ' ||abp.primer_nombre ||' '|| abp.segundo_nombre as nombres,\n" +
            "wfsc.codigo_estado_celular as codigoEstadoCelular,wfec.descripcion as descripcionEstadoCelular,e.campo4 as nombreEmpresa, rns.des_emp as empresa,\n" +
            "wfsc.codigo_centro_costos as codigoCentroCostos, rhcc.descripcion as descripcionCentroCostos, wfsc.total as valor,\n" +
            "scdet.numero_celular as numeroCelular, wfi.descripcion as descripcionItem ,wfcel.descripcion as modelo\n" +
            "from wf_solicitudes_colaborador wfsc\n" +
            "inner join ab_personas abp\n" +
            "on abp.codigo=wfsc.codigo_empleado\n" +
            "inner join rh_centros_costos rhcc\n" +
            "on rhcc.codigo=wfsc.codigo_centro_costos\n" +
            "inner join wf_estados_celular wfec\n" +
            "on wfsc.codigo_estado_celular= wfec.codigo\n" +
            "inner join wf_solicitudes_colaborador_det scdet\n" +
            "on wfsc.codigo=scdet.codigo_solicitud_colaborador\n" +
            "inner join wf_items wfi\n" +
            "on scdet.codigo_item=wfi.codigo\n" +
            "inner join ad_empresas e \n" +
            "on wfsc.codigo_empresa = e.codigo\n" +
            "left join wf_celulares wfcel\n" +
            "on scdet.codigo_celular=wfcel.codigo\n" +
            "inner join rh_rol_nomina_sap rns\n" +
            "on abp.identificacion=rns.identificacion\n" +
            "where wfsc.codigo_plantilla= :codigoPlantilla \n" +
            "and  wfsc.codigo_estado_solicitud=:codigoEstadoSolicitud \n" +
            "and wfi.codigo_proveedor= :codigoOperadora\n" +
            "and (wfsc.fecha_atencion between to_date(:fechaDesde,'YYYY-MM-DD') and to_date(:fechaHasta,'YYYY-MM-DD'))\n" +
            "and  rns.fec_carga_nomina=(select max(fec_carga_nomina) from rh_rol_nomina_sap where identificacion=  abp.identificacion)\n" +
            "order by nombres",nativeQuery = true)
    public List<ReporteCelularesResponse> reporteSolicitudesCelulares(@Param("codigoPlantilla") Long codigoPlantilla,
                                                                      @Param("fechaDesde") String fechaDesde,
                                                                      @Param("fechaHasta") String fechaHasta,
                                                                      @Param("codigoEstadoSolicitud") Long codigoEstadoSolicitud,
                                                                      @Param("codigoOperadora") Long codigoOperadora);
}
