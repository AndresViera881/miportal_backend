package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.PlantillaExtraordinariaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.PlantillasDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfPlantillasServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfPlantillasRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillas;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfPlantillasService implements WfPlantillasServicePortUseCase {

    private final WfPlantillasRepositoryPort repositoryPort;

    public WfPlantillasService(WfPlantillasRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }
    @Override public List<WfPlantillas> listarTodasProceso(Long cp) {
        return repositoryPort.listarTodasProceso(cp);
    }
    @Override public Page<WfPlantillas> listarTodas(Pageable p) {
        return repositoryPort.listarTodas(p);
    }
    @Override public Page<WfPlantillas>         buscarPorProceso(Long cp, Pageable p) {
        return repositoryPort.buscarPorProceso(cp, p);
    }
    @Override public Page<PlantillasDto>        buscarPlantillasPorProceso(Long cp, Pageable p) {
        return repositoryPort.buscarPlantillasPorProceso(cp, p);
    }
    @Override public WfPlantillas               buscarPoId(Long id) {
        return repositoryPort.buscarPoId(id).orElse(null);
    }
    @Override public WfPlantillas               guardar(WfPlantillas pl) {
        return repositoryPort.guardar(pl);
    }
    @Override public Long                       buscarUltimoRegistro() {
        return repositoryPort.buscarUltimoRegistro();
    }
    @Override public void                       eliminar(Long id) {
        repositoryPort.eliminar(id);
    }
    @Override public void                       actualizarPlantillaAExtraordinario(Long id) {
        repositoryPort.actualizarPlantillaAExtraordinario(id);
    }
    @Override public List<WfPlantillas>         buscarPlantillaDisponible(String fa, Long cp) {
        return repositoryPort.buscarPlantillaDisponible(fa, cp);
    }
    @Override public PlantillaExtraordinariaDto buscarPlantillaExtCodigoPersona(Long cp) {
        return repositoryPort.buscarPlantillaExtCodigoPersona(cp);
    }
    @Override public WfPlantillas               buscarPorProcesoMarca(Long cp, String cm, String fa) {
        return repositoryPort.buscarPorProcesoMarca(cp, cm, fa).orElse(null);
    }
    @Override public WfPlantillas               buscarPorProcesoyRegional(Long cp, Long cr) {
        return repositoryPort.buscarPorProcesoyRegional(cp, cr).orElse(null);
    }
    @Override public WfPlantillas               buscarPorProcesoyMarcaGenero(Long cp, String cm, String g, String fa) {
        return repositoryPort.buscarPorProcesoyMarcaGenero(cp, cm, g, fa).orElse(null);
    }
}
