package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.NivelesAprobacionDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfNivelAprobacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfNivelAprobacionRepositoryPort {
    WfNivelAprobacion guardar(WfNivelAprobacion nivel);
    Optional<WfNivelAprobacion> buscarPorCodigo(Long codigo);
    Page<NivelesAprobacionDto> buscarFiltrosBusqueda(Long codigo, String descripcion, List<String> estadosFiltros, Pageable pageable);
    List<CatalogoDto> listarCatalogoNivelesAprobacion();
}
