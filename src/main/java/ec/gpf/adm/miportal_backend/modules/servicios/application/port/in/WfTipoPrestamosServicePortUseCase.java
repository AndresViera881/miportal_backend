package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.TiposPrestamosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfTipoPrestamos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WfTipoPrestamosServicePortUseCase {
    WfTipoPrestamos guardar(WfTipoPrestamos tipoPrestamo);
    WfTipoPrestamos          buscarPorCodigo(Long codigo);
    List<TiposPrestamosDto> buscarTiposPrestamos();
    Page<TiposPrestamosDto> buscarFiltrosBusqueda(Long codigo, String descripcion, List<String> estadosFiltros, Pageable pageable);
    void                     actualizarEstadoProductoFid(Long codigoProducto, String activo);
}
