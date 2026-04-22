package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelulares;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfCelularesRepositoryPort {
    Page<CatalogoDto> listarTodas(Pageable pageable);
    List<CatalogoDto> listarCatalogoCelulares();
    List<WfCelulares>    listarCelularesPorlistaCodigos(List<Long> codigosCelulares);
    WfCelulares          guardar(WfCelulares celulares);
    Optional<WfCelulares> buscarPorCodigo(Long codigo);
    Page<CatalogoDto>    buscarFiltrosBusqueda(Long codigo, String nombre, List<String> estadosFiltros, Pageable pageable);
    void                 eliminar(Long codigo);
}
