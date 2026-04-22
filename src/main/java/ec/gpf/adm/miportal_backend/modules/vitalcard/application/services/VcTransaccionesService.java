package ec.gpf.adm.miportal_backend.modules.vitalcard.application.services;

import ec.gpf.adm.miportal_backend.modules.vitalcard.application.dto.TransaccionesTarjetaDto;
import ec.gpf.adm.miportal_backend.modules.vitalcard.application.port.in.VcTransaccionesServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.vitalcard.application.port.out.VcTransaccionesRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de VcTransacciones.
 * Refleja exactamente los métodos del VcTransaccionesService original.
 */

@Service
public class VcTransaccionesService implements VcTransaccionesServicePortUseCase {

    private final VcTransaccionesRepositoryPort vcTransaccionesRepositoryPort;

    public VcTransaccionesService(VcTransaccionesRepositoryPort vcTransaccionesRepositoryPort) {
        this.vcTransaccionesRepositoryPort = vcTransaccionesRepositoryPort;
    }

    @Override
    public List<TransaccionesTarjetaDto> buscarTransaccionesTarjeta(
            String numeroTarjeta, String mesConsulta, String anioConsulta) {
        return vcTransaccionesRepositoryPort
                .buscarTransaccionesTarjeta(numeroTarjeta, mesConsulta, anioConsulta);
    }

    @Override
    public List<TransaccionesTarjetaDto> buscarCuposTarjetasEmpleado(
            String identificacion, String mesConsulta, String anioConsulta) {
        return vcTransaccionesRepositoryPort
                .buscarCuposTarjetasEmpleado(identificacion, mesConsulta, anioConsulta);
    }
}
