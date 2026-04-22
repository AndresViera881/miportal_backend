package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.administracion.application.port.out.AdProvinciasRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdProvincia;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.mapper.ProvinciaMapper;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.repository.AdProvinciasJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AdProvinciaRepositoryAdapter implements AdProvinciasRepositoryPort {
    private final AdProvinciasJpaRepository jpaRepository;
    private final ProvinciaMapper mapper;

    public AdProvinciaRepositoryAdapter(AdProvinciasJpaRepository jpaRepository, ProvinciaMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<AdProvincia> listarProvincias() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
