package ec.gpf.adm.miportal_backend.modules.rrhh.application.services;

import ec.gpf.adm.miportal_backend.modules.rrhh.application.port.in.RhMapeoGestoresServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.rrhh.application.port.out.RhMapeoGestoresRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhMapeoGestores;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de RhMapeoGestores.
 * Solo depende del output port — nunca toca JPA directamente.
 */

@Service
public class RhMapeoGestoresService implements RhMapeoGestoresServicePortUseCase {
    private final RhMapeoGestoresRepositoryPort rhMapeoGestoresRepositoryPort;

    public RhMapeoGestoresService(RhMapeoGestoresRepositoryPort rhMapeoGestoresRepositoryPort) {
        this.rhMapeoGestoresRepositoryPort = rhMapeoGestoresRepositoryPort;
    }

    @Override
    public List<RhMapeoGestores> listarTodo() {
        return rhMapeoGestoresRepositoryPort.findAll();
    }
}
