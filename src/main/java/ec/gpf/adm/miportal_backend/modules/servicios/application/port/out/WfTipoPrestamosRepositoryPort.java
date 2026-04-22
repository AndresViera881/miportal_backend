package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.TiposPrestamosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfTipoPrestamos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfTipoPrestamosRepositoryPort {
    WfTipoPrestamos guardar(WfTipoPrestamos tipoPrestamo);
    Optional<WfTipoPrestamos> buscarPorCodigo(Long codigo);
    List<TiposPrestamosDto> buscarTiposPrestamos();
    Page<TiposPrestamosDto> buscarFiltrosBusqueda(Long codigo, String descripcion, List<String> estadosFiltros, Pageable pageable);
    void                     actualizarEstadoProductoFid(Long codigoProducto, String activo);
}
