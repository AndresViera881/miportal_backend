package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfPlantillasDetalleEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfPlantillasDetallePK;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.DetallePlantillaResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface WfPlantillasDetalleJpaRepository extends JpaRepository<WfPlantillasDetalleEntity, WfPlantillasDetallePK> {
    @Query(value="select * from wf_plantillas_detalle where codigo_plantilla = :codigo_plantilla ",nativeQuery = true)
    public List<WfPlantillasDetalleEntity> buscarPorCodigoPlantilla(@Param("codigo_plantilla") Long codigoPlantilla);

    @Transactional
    @Modifying
    @Query(value="delete from wf_plantillas_detalle where codigo_plantilla = :codigo_plantilla ",nativeQuery = true)
    public void eliminarDetalle(@Param("codigo_plantilla")Long codigo_plantilla);

    @Query(value="select wfpd.codigo_item as codigoItem, wfi.descripcion as descripcionItem, wfpd.cantidad_maxima as cantidadMaxima," +
            "wfpd.porcentaje_colaborador as porcentajeColaborador,wfpd.porcentaje_empresa as porcentajeEmpresa,\n" +
            "wfi.precio as precioItem,wfpd.codigo_color as codigoColor,wfc.descripcion as descripcionColor, wfpd.valor_referencial as valorReferencial, " +
            "wfi.codigo_proveedor as codigoProveedor, wp.codigo_persona as codigoPersona,abp.razon_social as razonSocial, " +
            "wfi.no_disponible as noDisponible \n" +
            "from wf_plantillas_detalle wfpd \n" +
            "inner join wf_items wfi \n" +
            "on wfi.codigo=wfpd.codigo_item " +
            "inner join wf_proveedores_GPFSERV wp \n" +
            "on wfi.codigo_proveedor = wp.codigo_persona \n" +
            "inner join ab_personas abp \n" +
            "on wp.codigo_persona = abp.codigo \n" +
            "left join wf_colores wfc \n" +
            "on wfc.codigo=wfpd.codigo_color \n" +
            "where wfpd.codigo_plantilla = :codigoPlantilla",nativeQuery = true)
    public List<DetallePlantillaResponse> buscarDetallePorCodigoPlantilla(@Param("codigoPlantilla") Long codigoPlantilla);
}
