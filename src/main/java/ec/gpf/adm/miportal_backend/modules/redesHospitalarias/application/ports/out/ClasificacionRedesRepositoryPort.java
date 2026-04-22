package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.out;


import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.CatalogoRedesDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfClasificacionRedes;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.projection.RedesHospitalariasFiltroResponse;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.response.RedesHospitalariasResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * OUTPUT PORT — persistencia para ClasificacionRedes.
 * Implementado por ClasificacionRedesJpaAdapter (infrastructure).
 */

public interface ClasificacionRedesRepositoryPort {
    WfClasificacionRedes save(WfClasificacionRedes clasificacionRedes);
    WfClasificacionRedes findById(Long codigo);
    Page<RedesHospitalariasDto> buscarFiltrosBusqueda(Long codigo, String nombre,
                                                                 List<String> estadosFiltro,
                                                                 Pageable pageable);
    List<CatalogoRedesDto> listarCatalogoRedes();
}
