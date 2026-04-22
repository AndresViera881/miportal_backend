package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.out;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.CatalogoRedesDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfTipoCentroSalud;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * OUTPUT PORT — persistencia para TipoCentroSalud.
 * Implementado por TipoCentroSaludJpaAdapter (infrastructure).
 */

public interface TipoCentroSaludRepositoryPort {
    WfTipoCentroSalud save(WfTipoCentroSalud tipoCentroSalud);

    WfTipoCentroSalud findById(Long codigo);

    Page<RedesHospitalariasDto> buscarFiltrosBusqueda(Long codigo, String nombre,
                                                      List<String> estadosFiltro,
                                                      Pageable pageable);

    List<CatalogoRedesDto> listarCatalogo();
}
