package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfTablasAmortizacionRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablasAmortizacion;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfTablasAmortizacionMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfTablaAmortizacionJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WfTablasAmortizacionJpaAdapter implements WfTablasAmortizacionRepositoryPort {

    private final WfTablaAmortizacionJpaRepository jpaRepository;
    private final WfTablasAmortizacionMapper mapper;

    public WfTablasAmortizacionJpaAdapter(WfTablaAmortizacionJpaRepository jpaRepository,
                                          WfTablasAmortizacionMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<WfTablasAmortizacion> buscarTodo() {
        return mapper.toDomainList(jpaRepository.findAll());
    }

    @Override
    public WfTablasAmortizacion guardar(WfTablasAmortizacion amortizacion) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(amortizacion)));
    }
}
