package ec.gpf.adm.miportal_backend.modules.vitalcard.application.port.out;

import ec.gpf.adm.miportal_backend.modules.vitalcard.domain.model.VcTarjetas;

import java.util.List;

/**
 * OUTPUT PORT — persistencia para VcTarjetas.
 * Implementado por VcTarjetasJpaAdapter (infrastructure).
 */

public interface VcTarjetasRepositoryPort {
    List<VcTarjetas> buscarTarjetasEmpleado(Long codigoPersona);
}
