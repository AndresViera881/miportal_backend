package ec.gpf.adm.miportal_backend.modules.vitalcard.application.services;

import ec.gpf.adm.miportal_backend.modules.vitalcard.application.port.in.VcTarjetasServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.vitalcard.application.port.out.VcTarjetasRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.vitalcard.domain.model.VcTarjetas;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de VcTarjetas.
 * Solo depende del output port — nunca toca JPA directamente.
 */

@Service
public class VcTarjetasService implements VcTarjetasServicePortUseCase {
    private final VcTarjetasRepositoryPort vcTarjetasRepositoryPort;

    public VcTarjetasService(VcTarjetasRepositoryPort vcTarjetasRepositoryPort) {
        this.vcTarjetasRepositoryPort = vcTarjetasRepositoryPort;
    }

    @Override
    public List<VcTarjetas> buscarTarjetasEmpleado(Long codigoPersona) {
        return vcTarjetasRepositoryPort.buscarTarjetasEmpleado(codigoPersona);
    }
}
