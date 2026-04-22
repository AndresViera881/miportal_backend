package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfPlantillaExtraordinariaServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfPlantillaExtraordinariaRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillaExtraordinaria;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfPlantillaExtraordinariaService implements WfPlantillaExtraordinariaServicePortUseCase {

    private final WfPlantillaExtraordinariaRepositoryPort repositoryPort;
    public WfPlantillaExtraordinariaService(WfPlantillaExtraordinariaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }
    @Override public WfPlantillaExtraordinaria guardar(WfPlantillaExtraordinaria pe) {
        return repositoryPort.guardar(pe);
    }
    @Override public List<WfPlantillaExtraordinaria> buscarBeneficiarios(Long cp) {
        return repositoryPort.buscarBeneficiarios(cp);
    }
    @Override public List<WfPlantillaExtraordinaria>  buscarBeneficiariosPorCodigoPersona(Long cp) {
        return repositoryPort.buscarBeneficiariosPorCodigoPersona(cp);
    }
    @Override public void                             eliminarBeneficiario(Long cp) {
        repositoryPort.eliminarBeneficiario(cp);
    }
    @Override public void                             eliminarBeneficiarioPersona(Long cp, Long cpers) {
        repositoryPort.eliminarBeneficiarioPersona(cp, cpers);
    }
}
