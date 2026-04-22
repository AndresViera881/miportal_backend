package ec.gpf.adm.miportal_backend.modules.servicios.application.services.gestionMatrizPrestamos;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ProductoFidDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfProductoFidServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfProductoFidRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfProductoFid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfProductoFidService implements WfProductoFidServicePortUseCase {

    private final WfProductoFidRepositoryPort repositoryPort;

    public WfProductoFidService(WfProductoFidRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public WfProductoFid guardar(WfProductoFid producto) {
        return repositoryPort.guardar(producto);
    }

    @Override
    public WfProductoFid buscarPorCodigo(Long codigo) {
        return repositoryPort.buscarPorCodigo(codigo).orElse(null);
    }

    @Override
    public Page<ProductoFidDto> buscarFiltrosBusqueda(Long codigo, String descripcion,
                                                      List<String> estadosFiltros, Pageable pageable) {
        return repositoryPort.buscarFiltrosBusqueda(codigo, descripcion, estadosFiltros, pageable);
    }

    @Override
    public List<CatalogoDto> listarCatalogoProductosFid() {
        return repositoryPort.listarCatalogoProductosFid();
    }
}
