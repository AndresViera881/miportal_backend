package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfRegistrosPlanDentalServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfRegistrosPlanDentalRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRegistrosPlanDental;
import org.springframework.stereotype.Service;

@Service
public class WfRegistrosPlanDentalService implements WfRegistrosPlanDentalServicePortUseCase {

    private final WfRegistrosPlanDentalRepositoryPort repositoryPort;

    public WfRegistrosPlanDentalService(WfRegistrosPlanDentalRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public WfRegistrosPlanDental guardar(WfRegistrosPlanDental registro) {
        return repositoryPort.guardar(registro);
    }

    @Override
    public WfRegistrosPlanDental buscarPorCodigo(Long codigo) {
        return repositoryPort.buscarPorCodigo(codigo).orElse(null);
    }

    @Override
    public void eliminar(Long codigo) {
        repositoryPort.eliminar(codigo);
    }

    @Override
    public WfRegistrosPlanDental buscarPorCodigoPersona(Long codigoPersona) {
        return repositoryPort.buscarPorCodigoPersona(codigoPersona).orElse(null);
    }
}
