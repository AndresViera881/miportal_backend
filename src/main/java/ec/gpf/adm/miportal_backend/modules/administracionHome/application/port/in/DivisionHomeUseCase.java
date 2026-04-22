package ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.in;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.DivisionHomeFiltroRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.DivisionHomeRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.CatalogoResponseDto;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.DivisionHomeResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface DivisionHomeUseCase {
    List<CatalogoResponseDto> listarCatalogoDivisiones();

    Page<DivisionHomeResponseDto> buscarConFiltros(DivisionHomeFiltroRequest filtro, Pageable pageable);

    DivisionHomeResponseDto buscarPorCodigo(Long codigo);

    DivisionHomeResponseDto guardar(DivisionHomeRequest request, String usuarioResponsable);

    DivisionHomeResponseDto actualizar(Long codigo, DivisionHomeRequest request, String usuarioResponsable);

    /**
     * Elimina la división Y sus AdminHome hijos.
     * Regla de negocio: no puede existir AdminHome sin su División.
     */
    void eliminar(Long codigo);
}
