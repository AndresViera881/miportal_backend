package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ProductoFidDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfProductoFid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WfProductoFidServicePortUseCase {
    WfProductoFid guardar(WfProductoFid producto);
    WfProductoFid          buscarPorCodigo(Long codigo);
    Page<ProductoFidDto> buscarFiltrosBusqueda(Long codigo, String descripcion, List<String> estadosFiltros, Pageable pageable);
    List<CatalogoDto>      listarCatalogoProductosFid();
}
