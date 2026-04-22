package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfRegistrosFideicomisoServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfRegistrosFideicomisoRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRegistrosFideicomiso;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfRegistrosFideicomisoService implements WfRegistrosFideicomisoServicePortUseCase {

    private final WfRegistrosFideicomisoRepositoryPort repositoryPort;

    public WfRegistrosFideicomisoService(WfRegistrosFideicomisoRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public WfRegistrosFideicomiso buscarPorCodigoPersona(Long codigoPersona) {
        return repositoryPort.buscarPorCodigoPersona(codigoPersona).orElse(null);
    }

    @Override
    public List<WfRegistrosFideicomiso> buscarPorIdentificacion(String identificacion) {
        return repositoryPort.buscarPorIdentificacion(identificacion);
    }

    @Override
    public WfRegistrosFideicomiso guardar(WfRegistrosFideicomiso registro) {
        return repositoryPort.guardar(registro);
    }
}
