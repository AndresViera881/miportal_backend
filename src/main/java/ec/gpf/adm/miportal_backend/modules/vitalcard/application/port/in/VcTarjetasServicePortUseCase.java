package ec.gpf.adm.miportal_backend.modules.vitalcard.application.port.in;

import ec.gpf.adm.miportal_backend.modules.vitalcard.domain.model.VcTarjetas;

import java.util.List;

/**
 * INPUT PORT — casos de uso para VcTarjetas.
 * Llamado por VitalcardController (infrastructure).
 * Implementado por VcTarjetasService (application).
 */

public interface VcTarjetasServicePortUseCase {
    List<VcTarjetas> buscarTarjetasEmpleado(Long codigoPersona);
}
