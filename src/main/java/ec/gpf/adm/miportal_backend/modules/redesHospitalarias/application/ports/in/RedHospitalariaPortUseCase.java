package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.in;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfRedHospitalaria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * INPUT PORT — casos de uso para RedHospitalaria.
 * Llamado por RedesHospitalariasController (infrastructure).
 * Implementado por RedHospitalariaService (application).
 */

public interface RedHospitalariaPortUseCase {
    WfRedHospitalaria guardar(WfRedHospitalaria redHospitalaria);
    WfRedHospitalaria buscarPorCodigo(Long codigo);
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
