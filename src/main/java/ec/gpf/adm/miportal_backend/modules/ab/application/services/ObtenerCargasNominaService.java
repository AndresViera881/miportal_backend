package ec.gpf.adm.miportal_backend.modules.ab.application.services;

import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbCargaNomina;
import ec.gpf.adm.miportal_backend.modules.ab.application.port.out.AbCargaNominaRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ObtenerCargasNominaService {
    private final AbCargaNominaRepositoryPort repository;
    public List<AbCargaNomina> ejecutar(Long codigoPersona) {
        return repository.buscarPorCodigoPersona(codigoPersona);
    }
}
