package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfNumbersRaffleServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfNumbersRaffleRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfNumbersRaffle;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfNumbersRaffleService implements WfNumbersRaffleServicePortUseCase {

    private final WfNumbersRaffleRepositoryPort repositoryPort;

    public WfNumbersRaffleService(WfNumbersRaffleRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public WfNumbersRaffle guardar(WfNumbersRaffle raffle) {
        return repositoryPort.guardar(raffle);
    }

    /**
     * Lógica de negocio propia: genera N números de rifa consecutivos
     * y los persiste en lote, retornando un resumen como String.
     */
    @Override
    public String crearNumerosRifa(int cantidad, Long codigoPersona, String nombreUsuario,
                                   Long codigoSolicitud, String estadoNumero) {
        for (int i = 0; i < cantidad; i++) {
            WfNumbersRaffle numero = new WfNumbersRaffle();
            numero.setCodigoPersona(codigoPersona);
            numero.setCodigoSolicitud(codigoSolicitud);
            numero.setEstado(estadoNumero);
            numero.setUsuarioIngreso(nombreUsuario);
            numero.setUsuarioActualizacion(nombreUsuario);
            repositoryPort.guardar(numero);
        }
        return "Se crearon " + cantidad + " números de rifa para la persona " + codigoPersona;
    }

    @Override
    public List<WfNumbersRaffle> buscarNumerosPorCodigoPersona(Long codigoSolicitud, Long codigoPersona) {
        return repositoryPort.buscarNumerosPorCodigoPersona(codigoSolicitud, codigoPersona);
    }

    @Override
    public void actualizarEstadoNumero(Long codigoPersona, String nombreUsuario, String estado) {
        repositoryPort.actualizarEstadoNumero(codigoPersona, nombreUsuario, estado);
    }
}
