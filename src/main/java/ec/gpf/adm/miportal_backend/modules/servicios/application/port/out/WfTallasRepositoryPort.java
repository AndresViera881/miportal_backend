package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallas;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfTallasRepositoryPort {
    Page<WfTallas> listarTodas(Pageable pageable);
    List<WfTallas> listarCatalogoTallas();
    WfTallas          guardar(WfTallas tallas);
    Optional<WfTallas> buscarPorCodigo(Long codigo);
    Page<CatalogoDto> buscarFiltrosBusqueda(Long codigo, String nombre, List<String> estadosFiltros, Pageable pageable);
    void              eliminar(Long codigo);
}
