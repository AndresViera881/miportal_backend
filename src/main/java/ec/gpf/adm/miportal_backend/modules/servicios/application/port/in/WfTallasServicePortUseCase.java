package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallas;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WfTallasServicePortUseCase {
    Page<WfTallas> listarTodas(Pageable pageable);
    List<WfTallas> listarCatalogoTallas();
    WfTallas          guardar(WfTallas tallas);
    WfTallas          buscarPorCodigo(Long codigo);
    Page<CatalogoDto> buscarFiltrosBusqueda(Long codigo, String nombre, List<String> estadosFiltros, Pageable pageable);
    void              eliminar(Long codigo);
}
