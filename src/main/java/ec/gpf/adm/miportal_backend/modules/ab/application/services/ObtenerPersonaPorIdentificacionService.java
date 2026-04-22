package ec.gpf.adm.miportal_backend.modules.ab.application.services;

import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbPersona;
import ec.gpf.adm.miportal_backend.modules.ab.application.port.out.AbPersonasRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ObtenerPersonaPorIdentificacionService {
    private final AbPersonasRepositoryPort repository;

    public AbPersona ejecutar(String identificacion) {
        return repository.findByIdentificacion(identificacion);
    }
}
