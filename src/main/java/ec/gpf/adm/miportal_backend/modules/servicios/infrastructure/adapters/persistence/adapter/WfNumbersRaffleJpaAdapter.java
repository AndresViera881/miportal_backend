package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfNumbersRaffleRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfNumbersRaffle;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfNumbersRaffleMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfNumbersRaffleJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WfNumbersRaffleJpaAdapter implements WfNumbersRaffleRepositoryPort {

    private final WfNumbersRaffleJpaRepository jpaRepository;
    private final WfNumbersRaffleMapper mapper;

    public WfNumbersRaffleJpaAdapter(WfNumbersRaffleJpaRepository jpaRepository,
                                     WfNumbersRaffleMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public WfNumbersRaffle guardar(WfNumbersRaffle raffle) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(raffle)));
    }

    @Override
    public List<WfNumbersRaffle> buscarNumerosPorCodigoPersona(Long codigoSolicitud,
                                                               Long codigoPersona) {
        return mapper.toDomainList(
                jpaRepository.buscarNumerosPorCodigoPersona(codigoSolicitud, codigoPersona));
    }

    // @Modifying + @Transactional en el JpaRepository — no retorna nada
    @Override
    public void actualizarEstadoNumero(Long codigoPersona, String nombreUsuario, String estado) {
        jpaRepository.actualizarEstadoNumero(codigoPersona, nombreUsuario, estado);
    }


}
