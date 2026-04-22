package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.ab.application.port.out.AbImagenRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagen;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagenId;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbImagenesPK;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.mapper.AbImagenEntityMapper;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.repository.AbImagenesJpaRepository;
import org.springframework.stereotype.Component;

/**
 * Implementa ImagenRepositoryPort (output port).
 * Único punto donde la capa de aplicación toca JPA para Imagen.
 */

@Component
public class AbImagenJpaAdapter implements AbImagenRepositoryPort {
    private final AbImagenesJpaRepository jpaRepository;
    private final AbImagenEntityMapper mapper;

    public AbImagenJpaAdapter(AbImagenesJpaRepository jpaRepository,
                              AbImagenEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public AbImagen findOneByUsername(String usuario) {
        return mapper.toDomain(jpaRepository.findOneByUsername(usuario));
    }

    @Override
    public AbImagen findById(AbImagenId id) {
        // Convierte el value object de dominio al PK embebido de JPA
        AbImagenesPK pk = new AbImagenesPK(id.getPersona(), id.getCodigo());
        return jpaRepository.findById(pk)
                .map(mapper::toDomain)
                .orElse(null);
    }

    @Override
    public AbImagen save(AbImagen imagen) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(imagen)));
    }
}
