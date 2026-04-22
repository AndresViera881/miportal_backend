package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfColores;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfColoresRepositoryPort {
    List<WfColores>     listarTodo();
    Page<WfColores>     listarTodas(Pageable pageable);
    WfColores           guardar(WfColores colores);
    Optional<WfColores> buscarPorCodigo(Long codigo);
    List<CatalogoDto>   listarCatalogoColores();
    Page<CatalogoDto>   buscarFiltrosBusqueda(Long codigo, String nombre, List<String> estadosFiltros, Pageable pageable);
    void                eliminar(Long codigo);
}
