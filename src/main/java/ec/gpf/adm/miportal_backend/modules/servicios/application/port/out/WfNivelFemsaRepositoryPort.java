package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.NivelesFemsaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfNivelFemsa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfNivelFemsaRepositoryPort {
    WfNivelFemsa guardar(WfNivelFemsa nivel);
    Optional<WfNivelFemsa> buscarPorCodigo(Long codigo);
    Page<NivelesFemsaDto> buscarFiltrosBusqueda(Long codigo, String descripcion, List<String> estadosFiltros, Pageable pageable);
    List<CatalogoDto> listarCatalogoNivelesFemsa();
    List<NivelesFemsaDto> listarCatalogoNivelesFemsaResponse();
}
