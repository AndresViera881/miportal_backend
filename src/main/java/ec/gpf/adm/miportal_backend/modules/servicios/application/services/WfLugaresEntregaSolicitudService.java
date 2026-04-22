package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfLugaresEntregaSolicitudServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfLugaresEntregaSolicitudRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLugaresEntregaSolicitud;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfLugaresEntregaSolicitudService implements WfLugaresEntregaSolicitudServicePortUseCase {

    private final WfLugaresEntregaSolicitudRepositoryPort repositoryPort;

    public WfLugaresEntregaSolicitudService(WfLugaresEntregaSolicitudRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }
    @Override public Page<WfLugaresEntregaSolicitud> listarTodas(Pageable p) {
        return repositoryPort.listarTodas(p);
    }
    @Override public Page<WfLugaresEntregaSolicitud> buscarPorProceso(Long cp, Pageable p) {
        return repositoryPort.buscarPorProceso(cp, p);
    }
    @Override public WfLugaresEntregaSolicitud guardar(WfLugaresEntregaSolicitud l) {
        return repositoryPort.guardar(l);
    }
    @Override public WfLugaresEntregaSolicitud buscarPorCodigo(Long id) {
        return repositoryPort.buscarPorCodigo(id).orElse(null);
    }
    @Override public List<WfLugaresEntregaSolicitud> buscarListaPorProcesoSucursal(Long cp, Long cs) {
        return repositoryPort.buscarListaPorProcesoSucursal(cp, cs);
    }
    @Override public List<CatalogoDto> buscarListaPorCodigoProceso(Long cp) {
        return repositoryPort.buscarListaPorCodigoProceso(cp);
    }
    @Override public Page<CatalogoDto> buscarFiltrosBusqueda(Long cp, Long c, Long cs, String d, List<String> e, Pageable p) {
        return repositoryPort.buscarFiltrosBusqueda(cp, c, cs, d, e, p);
    }
    @Override public void eliminar(Long id) {
        repositoryPort.eliminar(id);
    }
}
