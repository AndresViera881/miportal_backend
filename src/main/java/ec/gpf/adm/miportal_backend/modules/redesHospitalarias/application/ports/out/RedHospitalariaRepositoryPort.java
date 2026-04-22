package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.out;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfRedHospitalaria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * OUTPUT PORT — persistencia para RedHospitalaria.
 * Implementado por RedHospitalariaJpaAdapter (infrastructure).
 */

public interface RedHospitalariaRepositoryPort {

    WfRedHospitalaria save(WfRedHospitalaria redHospitalaria);
    WfRedHospitalaria findById(Long codigo);
    Page<RedesHospitalariasDto> buscarFiltrosBusqueda(Long codigoClasificacion,
                                                      Long codigoTipo,
                                                      String codigoProvincia,
                                                      String ciudad,
                                                      String nombre,
                                                      List<String> estadosFiltro,
                                                      Pageable pageable);

    List<RedesHospitalariasDto> reporteRedesHospitalarias(Long codigoClasificacion,
                                                          Long codigoTipo,
                                                          String codigoProvincia,
                                                          String ciudad,
                                                          String nombre,
                                                          List<String> estadosFiltro);

    List<RedesHospitalariasDto> catalogoNombres();
}
