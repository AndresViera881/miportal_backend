package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.repository;

import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.*;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfUsuariosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfUsuariosJpaRepository extends JpaRepository<WfUsuariosEntity,String> {
    @Query(value=
            "select p.codigo, p.identificacion,p.primer_apellido  || ' ' ||p.segundo_apellido|| ' ' ||p.primer_nombre ||' '|| p.segundo_nombre as nombres,\n" +
                    "p.sexo,p.estado_civil as estadoCivil, u.nombre_usuario as nombreUsuario ,rh.centro_costo as codigoCentroCosto, rhcc.descripcion as descripcionCentroCosto,rhmm.codigo as codigoMarca, rhmm.descripcion as descripcionMarca,\n" +
                    "ciu.nombre as nombreCiudad,rh.empresa as codigoEmpresa, abp.razon_social as razonSocial,abp.identificacion as idEmpresa, rh.fecha_ingreso as fechaIngreso,rhcc.instalacion as instalacion,\n" +
                    "rhc.descripcion as descripcionCargo,rns.fec_antiguedad as fechaAntiguedad,ads.codigo as codigoSucursal,ads.nombre as nombreSucursal,rns.des_emp as nombreEmpresa,\n" +
                    "rns.nivel_femsa as nivelFemsa,rns.supervisor_rh as supervisorRh, rns.neto_recibe_559 as netoRecibir, rher.codigo_regional as codigoRegionalSap,rhsap.descripcion as descripcionRegional, rhsap.regional as regional\n" +
                    "from ab_personas p\n" +
                    "inner join rh_rol_nomina_sap rns\n" +
                    "on p.identificacion=rns.identificacion and rownum=1\n" +
                    "left join rh_empleado_regional rher\n" +
                    "on rher.identificacion =rns.identificacion\n" +
                    "left join rh_regional_sap rhsap\n" +
                    "on rhsap.codigo=rher.codigo_regional\n" +
                    "left join ab_direcciones dir\n" +
                    "on dir.persona = p.codigo and dir.tipo=1\n" +
                    "left join ad_ciudades ciu\n" +
                    "on dir.ciudad = ciu.codigo\n" +
                    "inner join wf_usuarios u\n" +
                    "on p.codigo=u.codigo_persona\n" +
                    "inner join rh_contratos rh\n" +
                    "on p.codigo = rh.empleado\n" +
                    "inner join rh_centros_costos rhcc\n" +
                    "on rhcc.codigo= rh.centro_costo\n" +
                    "left join rh_mapeo_marca rhmm\n " +
                    "on rhcc.cpvar_2=rhmm.codigo " +
                    "inner join rh_cargos rhc\n" +
                    "on rhc.codigo=rh.cargo\n" +
                    "inner join ad_empresas e\n" +
                    "on e.codigo = rh.empresa\n" +
                    "inner join ad_sucursales ads\n" +
                    "on ads.instala_rrhh=rhcc.instalacion and rh.empresa=ads.empresa\n" +
                    "inner join ab_personas abp\n" +
                    "on abp.codigo = rh.empresa\n" +
                    "where u.nombre_usuario= :userName and rh.estado='A'" +
                    "and rns.fec_carga_nomina=(select max(fec_carga_nomina) from rh_rol_nomina_sap where identificacion=  p.identificacion)", nativeQuery = true)
    ResponseUsuarios getUserResponse(@Param("userName") String userName);

    @Query(value=
            "select p.primer_apellido  || ' ' ||p.segundo_apellido|| ' ' ||p.primer_nombre ||' '|| p.segundo_nombre as nombres, p.codigo as codigo,  p.identificacion as identificacion\n" +
                    "from ab_personas p\n" +
                    "    inner join wf_registros_fideicomiso rf\n" +
                    "    on p.codigo = rf.codigo_persona\n" +
                    "    inner join rh_contratos rh\n" +
                    "    on p.codigo =rh.empleado\n" +
                    "    where rh.estado='A'\n and p.identificacion = :cedula " +
                    "    order by primer_apellido asc",
            nativeQuery = true)
    UsuarioFideicomisoBasicoProjection obtenerUsuariosFideicomisoCedula(@Param("cedula") String cedula);
    @Query(value=
            "select p.primer_apellido  || ' ' ||p.segundo_apellido|| ' ' ||p.primer_nombre ||' '|| p.segundo_nombre as nombres, p.codigo as codigo,  p.identificacion as cedula,\n" +
                    "rx.monto,rx.plazo,rx.cuota, rx.codigo_motivo_prestamo as codigoMotivoPrestamo, rx.interes " +
                    "from ab_personas p\n" +
                    "    inner join wf_registros_fideicomiso rf\n" +
                    "    on p.codigo = rf.codigo_persona\n" +
                    "    inner join rh_contratos rh\n" +
                    "    on p.codigo =rh.empleado\n" +
                    "    inner join wf_plantilla_extraordinaria rx \n" +
                    "    on p.codigo =rx.codigo_persona \n" +
                    "    where rh.estado='A' and rx.codigo_plantilla = :codigoPlantilla " +
                    "    order by primer_apellido asc",
            nativeQuery = true)
    List<UsuarioFideicomisoProjection> obtenerUsuariosFideicomisoCodigo(@Param("codigoPlantilla") Long codigoPlantilla);

    @Query(value=
            "select abp.codigo as codigoPersona,\n" +
                    "abp.primer_apellido  || ' ' ||abp.segundo_apellido|| ' ' ||abp.primer_nombre ||' '|| abp.segundo_nombre as nombres,\n" +
                    "rhc.estado as estado,rhc.empresa as codigoEmpresa, ade.campo4 as nombreEmpresa\n" +
                    "from ab_personas abp \n" +
                    "inner join rh_contratos rhc\n" +
                    "on rhc.empleado=abp.codigo\n" +
                    "inner join ad_empresas ade\n" +
                    "on ade.codigo=rhc.empresa \n" +
                    "where abp.identificacion= :identificacion",
            nativeQuery = true)
    List<ColaboradorResponse> obtenerColaboradorIdentificacion(@Param("identificacion") String identificacion);

    @Query(value= "select wfu.nombre_usuario, wfu.codigo_persona,\n" +
            "abp.identificacion as identificacion \n" +
            "from wf_usuarios wfu\n" +
            "inner join ab_personas abp\n" +
            "on abp.codigo=wfu.codigo_persona\n" +
            "where wfu.nombre_usuario=:nombreUsuario",
            nativeQuery = true)
    LoginResponse buscarUsuario(@Param("nombreUsuario") String nombreUsuario);



    @Query(value= "SELECT NETO_RECIBE_559\n" +
            "    FROM RH_ROL_NOMINA_SAP\n" +
            "    WHERE IDENTIFICACION = :identificacion\n" +
            "    AND EXTRACT(MONTH FROM FEC_CARGA_NOMINA) = :mes" +
            "    AND EXTRACT(YEAR FROM FEC_CARGA_NOMINA) = :anio",
            nativeQuery = true)
    Double retornarNetoRecibirNominaOctubre(@Param("identificacion")String identificacion,
                                            @Param("mes")int mes,
                                            @Param("anio")int anio);
}
