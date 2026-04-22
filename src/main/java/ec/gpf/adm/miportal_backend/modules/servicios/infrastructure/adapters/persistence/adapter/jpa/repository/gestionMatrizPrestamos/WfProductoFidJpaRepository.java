package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.gestionMatrizPrestamos;

import ec.gpf.adm.miportal_backend.modules.administracion.application.dto.response.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.gestionMatrizPrestamos.WfProductoFidEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.ProductoFidResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfProductoFidJpaRepository extends JpaRepository<WfProductoFidEntity,Long> {
    @Query(value="select * from wf_productos_fid where activo='S' order by descripcion",nativeQuery = true)
    public List<CatalogoResponse> listarProductosFid();

    @Query(value="select wfpf.codigo,wfpf.codigo_fid as codigoFid, wfpf.descripcion,wfpf.destino_general as destinoGeneral, wfpf.activo," +
            "wfpf.usuario_actualizacion as usuarioActualizacion, wfpf.fecha_actualizacion as fechaActualizacion " +
            "from wf_productos_fid wfpf where codigo=COALESCE(:codigo,codigo) " +
            "and descripcion =COALESCE(:descripcion,descripcion) " +
            "and activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public Page<ProductoFidResponse> buscarFiltrosBusqueda(@Param("codigo")Long codigo,
                                                           @Param("descripcion")String descripcion,
                                                           @Param("estadosFiltro") List<String> estadosFiltro,
                                                           Pageable pageable);
}
