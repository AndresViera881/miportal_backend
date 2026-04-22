package ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.adapter.jpa;

import ec.gpf.adm.miportal_backend.modules.vitalcard.application.dto.TransaccionesTarjetaDto;
import ec.gpf.adm.miportal_backend.modules.vitalcard.application.port.out.VcTransaccionesRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.adapter.jpa.mapper.VitalcardEntityMapper;
import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.adapter.jpa.repository.VcTransaccionesJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Implementa VcTransaccionesRepositoryPort (output port).
 * Único punto donde la capa de aplicación toca JPA para VcTransacciones.
 */
@Component
public class VcTransaccionesJpaAdapter implements VcTransaccionesRepositoryPort {
    private final VcTransaccionesJpaRepository jpaRepository;
    private final VitalcardEntityMapper mapper;

    public VcTransaccionesJpaAdapter(VcTransaccionesJpaRepository jpaRepository,
                                     VitalcardEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public List<TransaccionesTarjetaDto> buscarTransaccionesTarjeta(
            String numeroTarjeta, String mesConsulta, String anioConsulta) {
        return mapper.toDtoList(
                jpaRepository.obtenerTransaccionesTarjetaEmpleado(
                        numeroTarjeta, mesConsulta, anioConsulta));
    }

    @Override
    public List<TransaccionesTarjetaDto> buscarCuposTarjetasEmpleado(
            String identificacion, String mesConsulta, String anioConsulta) {
        return mapper.toDtoList(
                jpaRepository.obtenerCuposTarjetasEmpleado(
                        identificacion, mesConsulta, anioConsulta));
    }
}
