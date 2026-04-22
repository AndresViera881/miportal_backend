package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfActualizacionSaldosEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.ActualizacionSaldosResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface WfActualizacionSaldosJpaRepository extends JpaRepository<WfActualizacionSaldosEntity,String> {
    @Transactional
    @Modifying
    @Query(value="UPDATE wf_actualizacion_saldos was SET (codigo_persona) =" +
            " (SELECT p.codigo FROM ab_personas p WHERE was.identificacion = p.identificacion) WHERE EXISTS " +
            " (SELECT 1 FROM ab_personas p WHERE was.identificacion = p.identificacion )",nativeQuery = true)
    public void actualizarSaldos();


    @Transactional
    @Modifying
    @Query(value="select * from wf_actualizacion_saldos act where codigo_persona is null",nativeQuery = true)
    public List<ActualizacionSaldosResponse> buscarNulosActualizacionSaldos();

    @Transactional
    @Modifying
    @Query(value="SELECT codigo_persona, identificacion\n" +
            "FROM wf_actualizacion_saldos\n" +
            "GROUP BY codigo_persona, identificacion\n" +
            "HAVING COUNT(codigo_persona) > 1",nativeQuery = true)
    public List<ActualizacionSaldosResponse>  buscarDuplicadosActualizacionSaldos();

    @Transactional
    @Modifying
    @Query(value="DELETE FROM WF_ACTUALIZACION_SALDOS",nativeQuery = true)
    public void elimnarDatosActualizacionSaldos();

    @Transactional
    @Modifying
    @Query(value="SELECT act.codigo_persona, act.identificacion\n" +
            "FROM wf_actualizacion_saldos act\n" +
            "WHERE NOT EXISTS (\n" +
            "    SELECT 1\n" +
            "    FROM wf_registros_fideicomiso rf\n" +
            "    WHERE rf.codigo_persona = act.codigo_persona\n" +
            ")",nativeQuery = true)
    public List<ActualizacionSaldosResponse> buscarCodigosNoExistentesRegFid();


    @Transactional
    @Modifying
    @Query(value="SELECT act.codigo_persona, act.identificacion\n" +
            "FROM wf_actualizacion_saldos act\n" +
            "WHERE NOT EXISTS (\n" +
            "    SELECT 1\n" +
            "    FROM wf_movimientos_fideicomiso mf\n" +
            "    WHERE mf.codigo_persona = act.codigo_persona\n" +
            ")",nativeQuery = true)
    public List<ActualizacionSaldosResponse> buscarCodigosNoExistentesMovFid();



    @Transactional
    @Modifying
    @Query(value="UPDATE WF_REGISTROS_FIDEICOMISO rf SET (VALOR_ACTUAL_AHORRO,CAPITAL_AHORRADO,INTERES_AHORRADO,SALDO_PRESTAMO_ACTUAL,FECHA_ACTUALIZACION_PRESTAMO,FECHA_ACTUALIZACION_AHORRO) = " +
            "   (SELECT was.cuota_ahorro_mensual,was.ahorro_sin_interes,was.interes,was.saldo_prestamo,was.fecha,was.fecha fecha2 \n" +
            "   FROM wf_actualizacion_saldos was WHERE rf.codigo_persona = was.codigo_persona) WHERE EXISTS (\n" +
            "   SELECT 1 FROM wf_actualizacion_saldos was WHERE rf.codigo_persona = was.codigo_persona )",nativeQuery = true)
    public void actualizarRegistroFideicomiso();

    @Transactional
    @Modifying
    @Query(value="insert into WF_MOVIMIENTOS_FIDEICOMISO  \n" +
            "(CODIGO,CODIGO_PERSONA,TIPO_MOVIMIENTO,NOMBRE_USUARIO,FECHA_MOVIMIENTO,VALOR,SALDO,PRESTAMO,INTERES)  " +
            "select (1+(select max(codigo) from WF_MOVIMIENTOS_FIDEICOMISO wmf where was.codigo_persona=wmf.codigo_persona)) AS rnumber, was.codigo_persona,\n" +
            "'AHO', was.nombre_usuario,was.fecha,was.cuota_ahorro_mensual,was.ahorro_con_interes,was.saldo_prestamo,was.interes \t\n" +
            "from wf_actualizacion_saldos was where was.codigo_persona is not null",nativeQuery = true)
    public void actualizarMovimientosFideicomiso();


    @Transactional
    @Modifying
    @Query(value="delete from wf_actualizacion_saldos where codigo= :codigo",nativeQuery = true)
    public void borrarActualizarSaldos(@Param("codigo") String codigo);


    @Modifying
    @Transactional
    @Query(value="delete from wf_movimientos_fideicomiso where  to_date(fecha_movimiento)=to_date(:fechaMovimiento, 'YYYY/MM/DD')",nativeQuery = true)
    public void  borrarUltimoMovimiento(@Param("fechaMovimiento") String fechaMovimiento);
}
