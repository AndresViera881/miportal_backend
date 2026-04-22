package ec.gpf.adm.miportal_backend.modules.rrhh.application.services;

import ec.gpf.adm.miportal_backend.modules.rrhh.application.port.in.RhMapeoMarcaServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.rrhh.application.port.out.RhMapeoMarcaRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhMapeoMarca;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de RhMapeoMarca.
 */

@Service
public class RhMapeoMarcaService implements RhMapeoMarcaServicePortUseCase {

    private final RhMapeoMarcaRepositoryPort rhMapeoMarcaRepositoryPort;

    public RhMapeoMarcaService(RhMapeoMarcaRepositoryPort rhMapeoMarcaRepositoryPort) {
        this.rhMapeoMarcaRepositoryPort = rhMapeoMarcaRepositoryPort;
    }

    @Override
    public List<RhMapeoMarca> listarCatalogoMarcas() {
        return rhMapeoMarcaRepositoryPort.findAll();
    }
}
