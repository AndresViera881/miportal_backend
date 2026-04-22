package ec.gpf.adm.miportal_backend.modules.seguridad.application.services;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.AplicacionPortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out.AplicacionRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.Aplicacion;
import org.springframework.stereotype.Service;

@Service
public class AplicacionService implements AplicacionPortUseCase {

    private final AplicacionRepositoryPort aplicacionRepositoryPort;

    public AplicacionService(AplicacionRepositoryPort aplicacionRepositoryPort) {
        this.aplicacionRepositoryPort = aplicacionRepositoryPort;
    }

    @Override
    public Aplicacion findById(String codigo) {
        return aplicacionRepositoryPort.findById(codigo);
    }
}
