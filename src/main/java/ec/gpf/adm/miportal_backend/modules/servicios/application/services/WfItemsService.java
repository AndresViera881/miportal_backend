package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ItemsDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfItemsServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfItemsRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfItems;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfItemsService implements WfItemsServicePortUseCase {
    private final WfItemsRepositoryPort repositoryPort;

    public WfItemsService(WfItemsRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<WfItems> listarPorCodigoProceso(Long cp) {
        return repositoryPort.listarPorCodigoProceso(cp);
    }
    @Override
    public List<ItemsDto>    buscarItemPorDescripcion(String d) {
        return repositoryPort.buscarItemPorDescripcion(d);
    }
    @Override
    public List<CatalogoDto> listarCatalogoItemsPorProceso(Long cp) {
        return repositoryPort.listarCatalogoItemsPorProceso(cp);
    }
    @Override
    public List<CatalogoDto> listarCatalogoItemsFiltrosPorProceso(Long cp) {
        return repositoryPort.listarCatalogoItemsFiltrosPorProceso(cp);
    }
    @Override
    public List<WfItems> listarItemsPorlistaCodigos(List<Long> cs) {
        return repositoryPort.listarItemsPorlistaCodigos(cs);
    }
    @Override
    public Page<WfItems> buscarItemsPorFiltros(Long cp, Long c, Long cpv, String d, String g, Pageable p) {
        return repositoryPort.buscarItemsPorFiltros(cp, c, cpv, d, g, p);
    }
    @Override
    public Page<ItemsDto> buscarItemsResponsePorFiltros(Long cp, Long c, Long cpv, String d, List<String> e, Pageable p) {
        return repositoryPort.buscarItemsResponsePorFiltros(cp, c, cpv, d, e, p);
    }
    @Override
    public Page<ItemsDto> buscarItemsUniformesPorFiltros(Long cp, Long c, Long cpv, String d, String g, List<String> e, Pageable p) {
        return repositoryPort.buscarItemsUniformesPorFiltros(cp, c, cpv, d, g, e, p);
    }
    @Override
    public Page<ItemsDto> buscarItemsPorFiltrosCelulares(Long cp, Long c, Long cpv, String d, List<String> e, Pageable p) {
        return repositoryPort.buscarItemsPorFiltrosCelulares(cp, c, cpv, d, e, p);
    }
    @Override
    public List<CatalogoDto> buscarPorCodigoProcesoGenero(Long cp, String g) {
        return repositoryPort.buscarPorCodigoProcesoGenero(cp, g);
    }
    @Override
    public List<WfItems> buscarPorCodigoProveedor(Long cpv) {
        return repositoryPort.buscarPorCodigoProveedor(cpv);
    }
    @Override
    public Page<WfItems> buscarPorProceso(Long cp, Pageable p) {
        return repositoryPort.buscarPorProceso(cp, p);
    }
    @Override
    public Page<ItemsDto> buscarItemsResponsePorProceso(Long cp, Pageable p) {
        return repositoryPort.buscarItemsResponsePorProceso(cp, p);
    }
    @Override
    public Page<WfItems> listarTodas(Pageable p) {
        return repositoryPort.listarTodas(p);
    }
    @Override
    public WfItems guardar(WfItems i) {
        return repositoryPort.guardar(i);
    }
    @Override
    public WfItems buscarPorCodigo(Long id) {
        return repositoryPort.buscarPorCodigo(id).orElse(null);
    }
    @Override
    public void eliminar(Long id) {
        repositoryPort.eliminar(id);
    }

}
