package ec.gpf.adm.miportal_backend.modules.vitalcard.application.port.in;

import ec.gpf.adm.miportal_backend.modules.vitalcard.application.dto.TransaccionesTarjetaDto;

import java.util.List;

/**
 * INPUT PORT — casos de uso para VcTransacciones.
 * Llamado por VitalcardController (infrastructure).
 * Implementado por VcTransaccionesService (application).
 */

public interface VcTransaccionesServicePortUseCase {
    List<TransaccionesTarjetaDto> buscarTransaccionesTarjeta(
            String numeroTarjeta, String mesConsulta, String anioConsulta);

    List<TransaccionesTarjetaDto> buscarCuposTarjetasEmpleado(
            String identificacion, String mesConsulta, String anioConsulta);
}
