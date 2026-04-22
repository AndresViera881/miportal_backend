package ec.gpf.adm.miportal_backend.modules.seguridad.application.services;


import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.PreguntaResetClavePortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out.PreguntaResetClaveRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.PreguntaResetClave;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PreguntaResetClaveService implements PreguntaResetClavePortUseCase {
    private final PreguntaResetClaveRepositoryPort preguntaResetClaveRepositoryPort;

    public PreguntaResetClaveService(PreguntaResetClaveRepositoryPort preguntaResetClaveRepositoryPort) {
        this.preguntaResetClaveRepositoryPort = preguntaResetClaveRepositoryPort;
    }

    @Override
    public List<PreguntaResetClave> listarPreguntasResetClave() {
        return preguntaResetClaveRepositoryPort.findAll();
    }
}
