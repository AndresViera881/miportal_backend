package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfNumbersRaffle;

import java.util.List;

public interface WfNumbersRaffleRepositoryPort {
    WfNumbersRaffle guardar(WfNumbersRaffle raffle);
    List<WfNumbersRaffle> buscarNumerosPorCodigoPersona(Long codigoSolicitud, Long codigoPersona);
    void                      actualizarEstadoNumero(Long codigoPersona, String nombreUsuario, String estado);
}
