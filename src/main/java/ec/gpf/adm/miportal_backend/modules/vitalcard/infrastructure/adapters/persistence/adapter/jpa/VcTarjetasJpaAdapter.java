package ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.adapter.jpa;

import ec.gpf.adm.miportal_backend.modules.vitalcard.application.port.out.VcTarjetasRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.vitalcard.domain.model.VcTarjetas;
import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.adapter.jpa.mapper.VitalcardEntityMapper;
import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.adapter.jpa.repository.VcTarjetasJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Implementa VcTarjetasRepositoryPort (output port).
 * Único punto donde la capa de aplicación toca JPA para VcTarjetas.
 */
@Component
public class VcTarjetasJpaAdapter implements VcTarjetasRepositoryPort {
    private final VcTarjetasJpaRepository jpaRepository;
    private final VitalcardEntityMapper mapper;

    public VcTarjetasJpaAdapter(VcTarjetasJpaRepository jpaRepository,
                                VitalcardEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public List<VcTarjetas> buscarTarjetasEmpleado(Long codigoPersona) {
        return mapper.toTarjetasDomainList(
                jpaRepository.obtenerListaTarjetasEmpleado(codigoPersona));
    }
}
