package ec.gpf.adm.miportal_backend.modules.servicios.application.services.gestionMatrizPrestamos;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.TiposPrestamosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfTipoPrestamosServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfTipoPrestamosRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfTipoPrestamos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfTipoPrestamosService implements WfTipoPrestamosServicePortUseCase {

    private final WfTipoPrestamosRepositoryPort repositoryPort;

    public WfTipoPrestamosService(WfTipoPrestamosRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public WfTipoPrestamos guardar(WfTipoPrestamos tipoPrestamo) {
        return repositoryPort.guardar(tipoPrestamo);
    }

    @Override
    public WfTipoPrestamos buscarPorCodigo(Long codigo) {
        return repositoryPort.buscarPorCodigo(codigo).orElse(null);
    }

    @Override
    public List<TiposPrestamosDto> buscarTiposPrestamos() {
        return repositoryPort.buscarTiposPrestamos();
    }

    @Override
    public Page<TiposPrestamosDto> buscarFiltrosBusqueda(Long codigo, String descripcion,
                                                         List<String> estadosFiltros, Pageable pageable) {
        return repositoryPort.buscarFiltrosBusqueda(codigo, descripcion, estadosFiltros, pageable);
    }

    @Override
    public void actualizarEstadoProductoFid(Long codigoProducto, String activo) {
        repositoryPort.actualizarEstadoProductoFid(codigoProducto, activo);
    }
}
