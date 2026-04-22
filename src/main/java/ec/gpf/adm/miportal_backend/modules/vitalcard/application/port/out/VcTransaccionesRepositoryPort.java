package ec.gpf.adm.miportal_backend.modules.vitalcard.application.port.out;

import ec.gpf.adm.miportal_backend.modules.vitalcard.application.dto.TransaccionesTarjetaDto;

import java.util.List;

/**
 * OUTPUT PORT — persistencia para VcTransacciones.
 * Implementado por VcTransaccionesJpaAdapter (infrastructure).
 * Las dos queries devuelven TransaccionesTarjetaDto (projection → DTO)
 * porque son JOINs enriquecidos — no modelos de dominio planos.
 */

public interface VcTransaccionesRepositoryPort {
    List<TransaccionesTarjetaDto> buscarTransaccionesTarjeta(
            String numeroTarjeta, String mesConsulta, String anioConsulta);

    List<TransaccionesTarjetaDto> buscarCuposTarjetasEmpleado(
            String identificacion, String mesConsulta, String anioConsulta);
}
