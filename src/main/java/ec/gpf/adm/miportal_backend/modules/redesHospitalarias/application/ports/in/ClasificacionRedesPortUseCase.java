package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.in;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.CatalogoRedesDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfClasificacionRedes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * INPUT PORT — casos de uso para ClasificacionRedes.
 * Llamado por ClasificacionRedesController (infrastructure).
 * Implementado por ClasificacionRedesService (application).
 */

public interface ClasificacionRedesPortUseCase {

    WfClasificacionRedes guardar(WfClasificacionRedes clasificacionRedes);
    WfClasificacionRedes buscarPorCodigo(Long codigo);
    Page<RedesHospitalariasDto> buscarFiltrosBusqueda(Long codigo, String nombre,
                                                      List<String> estadosFiltro,
                                                      Pageable pageable);

    List<CatalogoRedesDto> listarCatalogo();
}
