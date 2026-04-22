package ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.out;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.CatalogoResponseDto;
import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.DivisionHome;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface DivisionHomeRepositoryPort {
    List<CatalogoResponseDto> listardivisionesHome();
    Page<DivisionHome> buscarFiltrosBusqueda(Long codigo, List<String> estadosFiltro, Pageable pageable);
    Optional<DivisionHome> findById(Long codigo);
    DivisionHome save(DivisionHome divisionHome);
    void deleteById(Long codigo);
}
