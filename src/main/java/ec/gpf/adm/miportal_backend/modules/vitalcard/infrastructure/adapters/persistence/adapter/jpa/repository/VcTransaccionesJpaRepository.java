package ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.adapter.jpa.projection.TransaccionesTarjetaResponse;
import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.entity.VcTransaccionesEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface VcTransaccionesJpaRepository extends JpaRepository<VcTransaccionesEntity, BigDecimal> {
    @Query(value="select vct.fecha_transaccion as fechaTransaccion, \n" +
            "vct.numero_factura as documento,vct.tipo_movimiento as tipoMovimiento,\n" +
            "adf.nombre as descripcion, vct.valor as valor,\n" +
            "extract(month from vct.fecha_transaccion) as mesConsulta,\n" +
            "extract(year from vct.fecha_transaccion) as anioConsulta\n" +
            "from vc_transacciones vct\n" +
            "left join ad_farmacias adf \n" +
            "on adf.codigo=vct.farmacia\n" +
            "where numero_tarjeta= :numeroTarjeta \n" +
            "and (extract(month from vct.fecha_transaccion)= :mesConsulta) \n" +
            "and (extract(year from vct.fecha_transaccion)= :anioConsulta) order by vct.fecha_transaccion ",nativeQuery = true)
    public List<TransaccionesTarjetaResponse> obtenerTransaccionesTarjetaEmpleado(@Param("numeroTarjeta")String numeroTarjeta,
                                                                                  @Param("mesConsulta")String mesConsulta,
                                                                                  @Param("anioConsulta")String anioConsulta);
    @Query(value="select vct.cupo, vct.numero_tarjeta as numeroTarjeta, sum(vctr.valor) as cupoUtilizado \n" +
            "from vc_tarjetas vct \n" +
            "left join vc_transacciones vctr\n" +
            "on vctr.numero_tarjeta=vct.numero_tarjeta\n" +
            "inner join ab_personas abp\n" +
            "on abp.codigo=vct.codigo_persona\n" +
            "where abp.identificacion= :identificacion and vct.producto_vitalcard= 'VCON' and vct.estado_tarjeta=1\n" +
            "and (extract(month from vctr.fecha_transaccion)= :mesConsulta) \n" +
            "and (extract(year from vctr.fecha_transaccion)= :anioConsulta) group by vct.cupo, vct.numero_tarjeta",nativeQuery = true)
    public List<TransaccionesTarjetaResponse> obtenerCuposTarjetasEmpleado(@Param("identificacion")String identificacion,
                                                                           @Param("mesConsulta")String mesConsulta,
                                                                           @Param("anioConsulta")String anioConsulta);
}
