package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLugaresEntregaSolicitud;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfLugaresEntregaSolicitudRepositoryPort {
    Page<WfLugaresEntregaSolicitud> listarTodas(Pageable pageable);
    Page<WfLugaresEntregaSolicitud> buscarPorProceso(Long codigoProceso, Pageable pageable);
    WfLugaresEntregaSolicitud        guardar(WfLugaresEntregaSolicitud lugar);
    Optional<WfLugaresEntregaSolicitud> buscarPorCodigo(Long codigo);
    List<WfLugaresEntregaSolicitud> buscarListaPorProcesoSucursal(Long codigoProceso, Long codigoSucursal);
    List<CatalogoDto>                buscarListaPorCodigoProceso(Long codigoProceso);
    Page<CatalogoDto>                buscarFiltrosBusqueda(Long codigoProceso, Long codigo, Long codigoSucursal, String descripcion, List<String> estadosFiltros, Pageable pageable);
    void                             eliminar(Long codigo);
}
