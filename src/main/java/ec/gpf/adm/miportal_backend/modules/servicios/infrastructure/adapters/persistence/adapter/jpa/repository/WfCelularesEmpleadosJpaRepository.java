package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCelularesEmpleadosEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.CelularesEmpleadosResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

public interface WfCelularesEmpleadosJpaRepository extends JpaRepository<WfCelularesEmpleadosEntity,String> {
    @Query(value="select wfce.numero_celular as numeroCelular,wfce.codigo_persona as codigoPersona, wfce.aceptacion as aceptacion,\n" +
            "                       wfce.fecha_aceptacion as fechaAceptacion, wfce.fecha_renovacion as fechaRenovacion, wfce.modelo_equipo as modeloEquipo,\n" +
            "                        wfce.codigo_estado_celular as codigoEstadoCelular, wfec.descripcion as descripcionEstadoCelular, \n" +
            "                        wfce.ultimo_estado_celular as codigoUltimoEstadoCelular, wfuec.descripcion as descripcionUltimoEstado,\n" +
            "                        wfce.codigo_proveedor as codigoProveedor,\n" +
            "                        abp.razon_social as razonSocialProveedor, wfce.activo, wfce.ultimo_estado_celular as ultimoEstadoCelular,\n" +
            "                        wfce.fecha_modificacion as fechaModificacion, wfce.usuario_modificacion as usuarioModificacion, wfce.comentario as comentario,\n" +
            "                        scd.codigo_solicitud_colaborador as codigoSolicitud, sc.fecha_entrega\n" +
            "                        from wf_celulares_empleados wfce\n" +
            "                        inner join wf_estados_celular wfec\n" +
            "                        on wfce.codigo_estado_celular= wfec.codigo\n" +
            "                        left join wf_estados_celular wfuec\n" +
            "                        on wfce.ultimo_estado_celular = wfuec.codigo\n" +
            "                        inner join ab_personas abp\n" +
            "                        on wfce.codigo_proveedor= abp.codigo\n" +
            "                        left join wf_solicitudes_colaborador_det scd\n" +
            "                        on scd.numero_celular=wfce.numero_celular\n" +
            "                        inner join wf_solicitudes_colaborador sc\n" +
            "                        on sc.codigo=scd.codigo_solicitud_colaborador\n" +
            "                        inner join (select wfce.numero_celular, max(sc.fecha_entrega)fechaMaxima\n" +
            "                        from wf_celulares_empleados wfce\n" +
            "                        left join wf_solicitudes_colaborador_det scd\n" +
            "                        on scd.numero_celular=wfce.numero_celular\n" +
            "                        inner join wf_solicitudes_colaborador sc\n" +
            "                        on sc.codigo=scd.codigo_solicitud_colaborador                        \n" +
            "                        where codigo_persona= :codigoPersona and wfce.activo='S' group by wfce.numero_celular) sq\n" +
            "                        on sq.numero_celular=wfce.numero_celular and sq.fechaMaxima=sc.fecha_entrega\n" +
            "                        where codigo_persona= :codigoPersona and wfce.activo='S' ",nativeQuery = true)
    public List<CelularesEmpleadosResponse> listarPorCodigoPersona(@Param("codigoPersona")Long codigoPersona);

    @Query(value="select wfce.numero_celular as numeroCelular,wfce.codigo_persona as codigoPersona, wfce.aceptacion as aceptacion,\n" +
            "           wfce.fecha_aceptacion as fechaAceptacion, wfce.fecha_renovacion as fechaRenovacion, wfce.modelo_equipo as modeloEquipo,\n" +
            "            wfce.codigo_estado_celular as codigoEstadoCelular, wfec.descripcion as descripcionEstadoCelular, \n" +
            "            wfce.ultimo_estado_celular as codigoUltimoEstadoCelular, wfuec.descripcion as descripcionUltimoEstado,\n" +
            "            wfce.codigo_proveedor as codigoProveedor,\n" +
            "            abp.razon_social as razonSocialProveedor, wfce.activo, wfce.ultimo_estado_celular as ultimoEstadoCelular,\n" +
            "            wfce.fecha_modificacion as fechaModificacion, wfce.usuario_modificacion as usuarioModificacion, wfce.comentario as comentario\n" +
            "            from wf_celulares_empleados wfce\n" +
            "            inner join wf_estados_celular wfec\n" +
            "            on wfce.codigo_estado_celular= wfec.codigo\n" +
            "            left join wf_estados_celular wfuec\n" +
            "            on wfce.ultimo_estado_celular = wfuec.codigo\n" +
            "            inner join ab_personas abp\n" +
            "            on wfce.codigo_proveedor= abp.codigo\n" +
            "            where codigo_persona= :codigoPersona",nativeQuery = true)
    public List<CelularesEmpleadosResponse> listarTodosPorCodigoPersona(@Param("codigoPersona")Long codigoPersona);


    @Query(value="select * from wf_celulares_empleados wfce  where numero_celular= :numeroCelular",nativeQuery = true)
    public WfCelularesEmpleadosEntity consultarPorNumero(@Param("numeroCelular")String numeroCelular);

    @Transactional
    @Modifying
    @Query(value="update wf_celulares_empleados set codigo_estado_celular=6 where codigo_persona= :codigoPersona and numero_celular= :numeroCelular",nativeQuery = true)
    public void modificarEstadoCelular(@Param("codigoPersona")Long codigoPersona,@Param("numeroCelular")String numeroCelular);


    @Transactional
    @Modifying
    @Query(value="delete from wf_celulares_empleados where codigo_persona= :codigoPersona and numero_celular= :numeroCelular",nativeQuery = true)
    public void eliminarCelularEmpleado(@Param("codigoPersona")Long codigoPersona,@Param("numeroCelular")String numeroCelular);

    @Query(value="select wfce.numero_celular as numeroCelular,wfce.codigo_persona as codigoPersona, wfce.aceptacion as aceptacion,\n" +
            "wfce.fecha_aceptacion as fechaAceptacion, wfce.fecha_renovacion as fechaRenovacion, wfce.modelo_equipo as modeloEquipo,\n" +
            "wfce.codigo_estado_celular as codigoEstadoCelular, wfec.descripcion as descripcionEstadoCelular, wfce.codigo_proveedor as codigoProveedor,\n" +
            "abp.razon_social as razonSocialProveedor, wfce.activo, wfce.ultimo_estado_celular as ultimoEstadoCelular," +
            "wfce.fecha_modificacion as fechaModificacion, wfce.usuario_modificacion as usuarioModificacion, wfce.comentario as comentario \n" +
            "from wf_celulares_empleados wfce \n" +
            "inner join wf_estados_celular wfec\n" +
            "on wfce.codigo_estado_celular= wfec.codigo  and wfce.codigo_estado_celular not in (6)\n" +
            "inner join ab_personas abp\n" +
            "on wfce.codigo_proveedor= abp.codigo\n" +
            "where codigo_persona= :codigoPersona",nativeQuery = true)
    public List<CelularesEmpleadosResponse> listarLineasPorCodigoPersona(@Param("codigoPersona")Long codigoPersona);

    /**
     * Cambio de estado a CAMBIO A PREPAGO por desvicnculación del colaborador.
     * @param fechaModificacion
     * @param usuarioModificacion
     * @param comentario
     * @param numeroCelular
     */
    @Transactional
    @Modifying
    @Query(value="update wf_celulares_empleados wfce set wfce.activo='N',\n" +
            "wfce.codigo_estado_celular=6,\n" +
            "wfce.fecha_modificacion= :fechaModificacion,\n" +
            "wfce.usuario_modificacion= :usuarioModificacion,\n" +
            "wfce.comentario=:comentario\n" +
            "where wfce.numero_celular= :numeroCelular",nativeQuery = true)
    public void cambiaraPrepagoPorAdmin(@Param("fechaModificacion") Date fechaModificacion,
                                        @Param("usuarioModificacion")String usuarioModificacion,
                                        @Param("comentario")String comentario,
                                        @Param("numeroCelular")String numeroCelular);
}
