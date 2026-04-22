package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.services;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.in.RedHospitalariaPortUseCase;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.out.RedHospitalariaRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfRedHospitalaria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de RedHospitalaria.
 */

@Service
public class RedHospitalariaService implements RedHospitalariaPortUseCase {

    private final RedHospitalariaRepositoryPort redHospitalariaRepositoryPort;

    public RedHospitalariaService(RedHospitalariaRepositoryPort redHospitalariaRepositoryPort) {
        this.redHospitalariaRepositoryPort = redHospitalariaRepositoryPort;
    }

    @Override
    public WfRedHospitalaria guardar(WfRedHospitalaria redHospitalaria) {
        return redHospitalariaRepositoryPort.save(redHospitalaria);
    }

    @Override
    public WfRedHospitalaria buscarPorCodigo(Long codigo) {
        return redHospitalariaRepositoryPort.findById(codigo);
    }

    @Override
    public Page<RedesHospitalariasDto> buscarFiltrosBusqueda(Long codigoClasificacion,
                                                             Long codigoTipo,
                                                             String codigoProvincia,
                                                             String ciudad,
                                                             String nombre,
                                                             List<String> estadosFiltro,
                                                             Pageable pageable) {
        return redHospitalariaRepositoryPort.buscarFiltrosBusqueda(
                codigoClasificacion, codigoTipo, codigoProvincia,
                ciudad, nombre, estadosFiltro, pageable);
    }

    @Override
    public List<RedesHospitalariasDto> reporteRedesHospitalarias(Long codigoClasificacion,
                                                                 Long codigoTipo,
                                                                 String codigoProvincia,
                                                                 String ciudad,
                                                                 String nombre,
                                                                 List<String> estadosFiltro) {
        return redHospitalariaRepositoryPort.reporteRedesHospitalarias(
                codigoClasificacion, codigoTipo, codigoProvincia,
                ciudad, nombre, estadosFiltro);
    }

    @Override
    public List<RedesHospitalariasDto> catalogoNombres() {
        return redHospitalariaRepositoryPort.catalogoNombres();
    }
}
