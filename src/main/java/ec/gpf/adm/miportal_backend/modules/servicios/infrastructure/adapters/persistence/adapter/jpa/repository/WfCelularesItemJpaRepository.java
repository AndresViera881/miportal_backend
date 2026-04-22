package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCelularesItemEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCelularesItemPk;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.CelularesItemsResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface WfCelularesItemJpaRepository extends JpaRepository<WfCelularesItemEntity, WfCelularesItemPk> {
    @Query(value="select * from wf_celulares_item where codigo_item = :codigoItem ",nativeQuery = true)
    public Page<WfCelularesItemEntity> buscarPorCodigoItem(@Param("codigoItem")Long codigoItem, Pageable pageable);

    @Query(value="select * from wf_celulares_item where codigo_item = :codigoItem and codigo_celular = :codigoCelular",nativeQuery = true)
    public WfCelularesItemEntity buscarPorCodigo(@Param("codigoItem")Long codigoItem, @Param("codigoCelular")Long codigoCelular );

    @Query(value="delete  from wf_celulares_item where codigo_item = :codigoItem and codigo_talla = :codigoCelular ",nativeQuery = true)
    public void eliminar(@Param("codigoItem")Long codigoItem,@Param("codigoCelular")Long codigoCelular );

    @Query(value="select * from wf_celulares_item where codigo_item in :codigosItems",nativeQuery = true)
    public List<WfCelularesItemEntity> buscarCelularesItemsPorCodigos(@Param("codigosItems") List<Long> codigosItems);

    @Query(value="select wfci.codigo_cabecera as codigoCabecera, wfci.precio as precioCabecera, wfci.no_disponible as noDisponibleCelularItem,\n" +
            "wfc.codigo as codigoCelular, wfc.descripcion as descripcionCelular,wfci.codigo_item as codigoItem, \n" +
            "wfcc.nombre_usuario as nombreUsuario, wfcc.fecha_ingreso as fechaIngreso, wfcc.anio,wfcc.mes,wfcc.no_disponible as noDisponibleCabecera, wfcc.codigo_proveedor as codigoProveedor \n" +
            "from wf_celulares_item wfci \n" +
            "inner join wf_celulares wfc\n" +
            "on wfci.codigo_celular=wfc.codigo\n" +
            "inner join wf_cabecera_celulares wfcc\n" +
            "on wfci.codigo_cabecera=wfcc.codigo\n" +
            "where codigo_item= :codigoItem  and  codigo_cabecera=(select max(codigo_cabecera) from wf_celulares_item where codigo_item= :codigoItem) order by codigo_cabecera desc",nativeQuery = true)
    public Page<CelularesItemsResponse> listarCelularesPlan(@Param("codigoItem") Long codigoItem, Pageable pageable);

    @Query(value="select wfci.codigo_item as codigoItem, wfci.codigo_cabecera as codigoCabecera, wfci.precio as precioCabecera, wfci.no_disponible as noDisponibleCelularItem,\n" +
            "wfc.codigo as codigoCelular, wfc.descripcion as descripcionCelular,wfc.activo as equipoActivo, \n" +
            "wfcc.nombre_usuario as nombreUsuario, wfcc.fecha_ingreso as fechaIngreso, wfcc.anio,wfcc.mes,wfcc.no_disponible as noDisponibleCabecera, wfcc.codigo_proveedor as codigoProveedor \n" +
            "from wf_celulares_item wfci \n" +
            "inner join wf_celulares wfc\n" +
            "on wfci.codigo_celular=wfc.codigo\n" +
            "inner join wf_cabecera_celulares wfcc\n" +
            "on wfci.codigo_cabecera=wfcc.codigo\n" +
            "where codigo_item= :codigoItem  and  codigo_cabecera=(select max(codigo_cabecera) from wf_celulares_item where codigo_item= :codigoItem) order by codigo_cabecera desc",nativeQuery = true)
    public List<CelularesItemsResponse> listarCelularesPlan(@Param("codigoItem") Long codigoItem);

    @Transactional
    @Modifying
    @Query(value="update wf_celulares_item set no_disponible= :noDisponible where codigo_cabecera= :codigoCabecera and " +
            "codigo_item = :codigoItem  and codigo_celular= :codigoCelular",nativeQuery = true)
    public void actualizarDisponibilidad(
            @Param("codigoCabecera") Long codigoCabecera,
            @Param("codigoItem") Long codigoItem,
            @Param("codigoCelular") Long codigoCelular,
            @Param("noDisponible") String noDisponible);
}
