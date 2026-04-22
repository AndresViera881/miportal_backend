package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.projection.RedesHospitalariasFiltroResponse;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.entity.WfRedesHospitalariasEntity;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.response.RedesHospitalariasResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfRedesHospitalariasJpaRepository extends JpaRepository<WfRedesHospitalariasEntity,Long> {
    @Query(value="select \n" +
            "wfrh.codigo,\n" +
            "wfrh.codigo_proveedor as codigoProveedor, wfps.nombre as nombreProveedor,\n" +
            "wfrh.codigo_clasificacion as codigoClasificacion,wfcr.nombre as nombreClasificacion,\n" +
            "wfrh.codigo_tipo as codigoTipo,wftc.nombre as nombreTipo,\n" +
            "wfrh.codigo_provincia as codigoProvincia, adp.nombre as nombreProvincia,\n" +
            "wfrh.ciudad,wfrh.nombre,wfrh.direccion,wfrh.telefono,wfrh.activo\n" +
            "from wf_redes_hospitalarias wfrh\n" +
            "left join wf_proveedores_salud wfps\n" +
            "on wfps.codigo=wfrh.codigo_proveedor\n" +
            "left join wf_clasificacion_redes wfcr\n" +
            "on wfcr.codigo=wfrh.codigo_clasificacion\n" +
            "left join wf_tipos_centros_salud wftc\n" +
            "on wftc.codigo=wfrh.codigo_tipo\n" +
            "left join ad_provincias adp\n" +
            "on adp.codigo= wfrh.codigo_provincia\n" +
            "where wfrh.codigo_clasificacion=COALESCE(:codigoClasificacion,wfrh.codigo_clasificacion)\n" +
            "and wfrh.codigo_tipo =COALESCE(:codigoTipo,wfrh.codigo_tipo)\n" +
            "and wfrh.codigo_provincia =COALESCE(:codigoProvincia,wfrh.codigo_provincia)\n" +
            "and  UPPER(wfrh.ciudad) =COALESCE(:ciudad,UPPER(wfrh.ciudad))\n" +
            "and UPPER(wfrh.nombre) =COALESCE(:nombre,UPPER(wfrh.nombre))\n" +
            "and wfrh.activo in :estadosFiltro order by wfrh.nombre asc",nativeQuery = true)
    public Page<RedesHospitalariasFiltroResponse> buscarFiltrosBusqueda(@Param("codigoClasificacion")Long codigoClasificacion,
                                                                        @Param("codigoTipo")Long codigoTipo,
                                                                        @Param("codigoProvincia")String codigoProvincia,
                                                                        @Param("ciudad")String ciudad,
                                                                        @Param("nombre")String nombre,
                                                                        @Param("estadosFiltro") List<String> estadosFiltro,
                                                                        Pageable pageable);

    @Query(value="select \n" +
            "wfrh.codigo,\n" +
            "wfrh.codigo_proveedor as codigoProveedor, wfps.nombre as nombreProveedor,\n" +
            "wfrh.codigo_clasificacion as codigoClasificacion,wfcr.nombre as nombreClasificacion,\n" +
            "wfrh.codigo_tipo as codigoTipo,wftc.nombre as nombreTipo,\n" +
            "wfrh.codigo_provincia as codigoProvincia, adp.nombre as nombreProvincia,\n" +
            "wfrh.ciudad,wfrh.nombre,wfrh.direccion,wfrh.telefono,wfrh.activo\n" +
            "from wf_redes_hospitalarias wfrh\n" +
            "left join wf_proveedores_salud wfps\n" +
            "on wfps.codigo=wfrh.codigo_proveedor\n" +
            "left join wf_clasificacion_redes wfcr\n" +
            "on wfcr.codigo=wfrh.codigo_clasificacion\n" +
            "left join wf_tipos_centros_salud wftc\n" +
            "on wftc.codigo=wfrh.codigo_tipo\n" +
            "left join ad_provincias adp\n" +
            "on adp.codigo= wfrh.codigo_provincia\n" +
            "where wfrh.codigo_clasificacion=COALESCE(:codigoClasificacion,wfrh.codigo_clasificacion)\n" +
            "and wfrh.codigo_tipo =COALESCE(:codigoTipo,wfrh.codigo_tipo)\n" +
            "and wfrh.codigo_provincia =COALESCE(:codigoProvincia,wfrh.codigo_provincia)\n" +
            "and wfrh.ciudad =COALESCE(:ciudad,wfrh.ciudad)\n" +
            "and wfrh.nombre =COALESCE(:nombre,wfrh.nombre)\n" +
            "and wfrh.activo in :estadosFiltro order by wfrh.nombre asc",nativeQuery = true)
    public List<RedesHospitalariasFiltroResponse> reporteRedesHospitalarias(@Param("codigoClasificacion")Long codigoClasificacion,
                                                                      @Param("codigoTipo")Long codigoTipo,
                                                                      @Param("codigoProvincia")String codigoProvincia,
                                                                      @Param("ciudad")String ciudad,
                                                                      @Param("nombre")String nombre,
                                                                      @Param("estadosFiltro") List<String> estadosFiltro);

    @Query(value="select wfrh.nombre from wf_redes_hospitalarias wfrh",nativeQuery = true)
    public List <RedesHospitalariasFiltroResponse> listaNombresRedesHospitalarias();
}
