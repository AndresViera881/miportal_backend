package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfNumbersRaffle;

import java.util.List;

public interface WfNumbersRaffleServicePortUseCase {
    WfNumbersRaffle guardar(WfNumbersRaffle raffle);
    String                   crearNumerosRifa(int cantidad, Long codigoPersona, String nombreUsuario, Long codigoSolicitud, String estadoNumero);
    List<WfNumbersRaffle> buscarNumerosPorCodigoPersona(Long codigoSolicitud, Long codigoPersona);
    void                     actualizarEstadoNumero(Long codigoPersona, String nombreUsuario, String estado);
}
