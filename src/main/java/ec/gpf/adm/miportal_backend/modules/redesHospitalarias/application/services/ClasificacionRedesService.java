package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.services;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.CatalogoRedesDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.in.ClasificacionRedesPortUseCase;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.out.ClasificacionRedesRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfClasificacionRedes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de ClasificacionRedes.
 * Solo depende del output port — nunca toca JPA directamente.
 */
@Service
public class ClasificacionRedesService implements ClasificacionRedesPortUseCase {

    private final ClasificacionRedesRepositoryPort clasificacionRedesRepositoryPort;

    public ClasificacionRedesService(ClasificacionRedesRepositoryPort clasificacionRedesRepositoryPort) {
        this.clasificacionRedesRepositoryPort = clasificacionRedesRepositoryPort;
    }

    @Override
    public WfClasificacionRedes guardar(WfClasificacionRedes clasificacionRedes) {
        return clasificacionRedesRepositoryPort.save(clasificacionRedes);
    }

    @Override
    public WfClasificacionRedes buscarPorCodigo(Long codigo) {
        return clasificacionRedesRepositoryPort.findById(codigo);
    }

    @Override
    public Page<RedesHospitalariasDto> buscarFiltrosBusqueda(Long codigo, String nombre,
                                                             List<String> estadosFiltro,
                                                             Pageable pageable) {
        return clasificacionRedesRepositoryPort.buscarFiltrosBusqueda(codigo, nombre, estadosFiltro, pageable);
    }

    @Override
    public List<CatalogoRedesDto> listarCatalogo() {
        return clasificacionRedesRepositoryPort.listarCatalogoRedes();
    }
}
