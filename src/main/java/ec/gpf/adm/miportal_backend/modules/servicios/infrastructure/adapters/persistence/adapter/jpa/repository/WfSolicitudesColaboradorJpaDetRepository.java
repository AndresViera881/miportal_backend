package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfSolicitudesColaboradorDetEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfSolicitudesColaboradoresDetPK;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.DetalleSolicitudResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface WfSolicitudesColaboradorJpaDetRepository extends JpaRepository<WfSolicitudesColaboradorDetEntity, WfSolicitudesColaboradoresDetPK> {
    @Query(value="select * from wf_solicitudes_colaborador_det where codigo_solicitud_colaborador = :codigo_solicitud_colaborador ",nativeQuery = true)
    public List<WfSolicitudesColaboradorDetEntity> buscarPorCodigoSolicitud(@Param("codigo_solicitud_colaborador") Long codigoSolicitudColaborador);

    @Query(value="select wfscd.linea as linea,wfscd.codigo_item as codigoItem,wfi.descripcion as descripcionItem,wfscd.codigo_talla as codigoTalla,\n" +
            "            wfi.codigo_proveedor as codigoProveedor,wfscd.codigo_celular as codigoCelular, wfcel.descripcion as descripcionCelular,\n" +
            "            wft.descripcion as descripcionTalla,wfscd.codigo_color as codigoColor,wfc.descripcion as descripcionColor, wfscd.cantidad_solicitada as cantidadSolicitada,\n" +
            "            wfscd.precio_unitario as precioUnitario, wfscd.precio_total as precioTotal,wfscd.numero_celular as numeroCelular,\n" +
            "            wfscd.subsidio_unitario as subsidioUnitario,wfscd.subsidio_total as subsidioTotal, wfscd.total as total, wfscd.porcentaje_empresa as porcentajeEmpresa,\n" +
            "            wfscd.porcentaje_colaborador as porcentajeColaborador,wfti.codigo_jde as codigoJde,wfci.precio as precioEquipo, wfscd.equipo_incluido as equipoIncluido," +
            "            wfscd.codigo_cabecera as codigoCabecera, wfscd.codigo_celular as codigoCelular \n" +
            "            from wf_solicitudes_colaborador_det wfscd\n" +
            "            inner join wf_items wfi\n" +
            "            on wfscd.codigo_item=wfi.codigo\n" +
            "            left join wf_tallas wft\n" +
            "            on wfscd.codigo_talla=wft.codigo\n" +
            "            left join wf_celulares wfcel\n" +
            "            on wfscd.codigo_celular=wfcel.codigo\n" +
            "            left join wf_celulares_item wfci\n" +
            "            on wfci.codigo_cabecera= wfscd.codigo_cabecera and wfci.codigo_celular=wfscd.codigo_celular and wfci.codigo_item=wfscd.codigo_item\n" +
            "            left join wf_colores wfc\n" +
            "            on wfscd.codigo_color=wfc.codigo\n" +
            "            left join wf_tallas_item wfti\n" +
            "            on wfscd.codigo_talla=wfti.codigo_talla and wfscd.codigo_item=wfti.codigo_item \n" +
            "            where codigo_solicitud_colaborador= :codigoSolicitudColaborador order by wfscd.linea",nativeQuery = true)
    public List<DetalleSolicitudResponse> buscarDetallePorCodigoSolicitud(@Param("codigoSolicitudColaborador") Long codigoSolicitudColaborador);

    @Transactional
    @Modifying
    @Query(value="delete from wf_solicitudes_colaborador where codigo_plantilla = :codigo_solicitud_colaborador ",nativeQuery = true)
    public void eliminarDetalleSolicitud(@Param("codigo_solicitud_colaborador")Long codigo_solicitud_colaborador);


    @Transactional
    @Modifying
    @Query(value="update wf_solicitudes_colaborador_det set numero_celular = :numeroCelular where codigo_solicitud_colaborador=:codigoSolicitudColaborador ",nativeQuery = true)
    public void actualizarDetalleSolicitud(@Param("codigoSolicitudColaborador")Long codigoSolicitudColaborador,
                                           @Param("numeroCelular")String numeroCelular);
}
