package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ItemsDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfItems;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfItemsRepositoryPort {
    List<WfItems> listarPorCodigoProceso(Long codigoProceso);
    List<ItemsDto>   buscarItemPorDescripcion(String descripcion);
    List<CatalogoDto> listarCatalogoItemsPorProceso(Long codigoProceso);
    List<CatalogoDto> listarCatalogoItemsFiltrosPorProceso(Long codigoProceso);
    List<WfItems>    listarItemsPorlistaCodigos(List<Long> codigosItems);
    Page<WfItems> buscarItemsPorFiltros(Long codigoProceso, Long codigo, Long codigoProveedor, String descripcion, String genero, Pageable pageable);
    Page<ItemsDto>   buscarItemsResponsePorFiltros(Long codigoProceso, Long codigo, Long codigoProveedor, String descripcion, List<String> estadosFiltros, Pageable pageable);
    Page<ItemsDto>   buscarItemsUniformesPorFiltros(Long codigoProceso, Long codigo, Long codigoProveedor, String descripcion, String genero, List<String> estadosFiltros, Pageable pageable);
    Page<ItemsDto>   buscarItemsPorFiltrosCelulares(Long codigoProceso, Long codigo, Long codigoProveedor, String descripcion, List<String> estadosFiltros, Pageable pageable);
    List<CatalogoDto> buscarPorCodigoProcesoGenero(Long codigoProceso, String genero);
    List<WfItems>    buscarPorCodigoProveedor(Long codigoProveedor);
    Page<WfItems>    buscarPorProceso(Long codigoProceso, Pageable pageable);
    Page<ItemsDto>   buscarItemsResponsePorProceso(Long codigoProceso, Pageable pageable);
    Page<WfItems>    listarTodas(Pageable pageable);
    WfItems          guardar(WfItems items);
    Optional<WfItems> buscarPorCodigo(Long codigo);
    void             eliminar(Long codigo);
}
