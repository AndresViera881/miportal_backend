package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.mapper;

import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagen;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagenId;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbImagenesEntity;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbImagenesPK;
import org.springframework.stereotype.Component;

@Component
public class AbImagenEntityMapper {
    public AbImagen toDomain(AbImagenesEntity entity) {
        if (entity == null) return null;
        AbImagen domain = new AbImagen();

        // Mapeo del PK compuesto → value object de dominio
        if (entity.getId() != null) {
            domain.setId(new AbImagenId(entity.getId().getPersona(), entity.getId().getCodigo()));
        }

        domain.setImagen(entity.getImagen());
        domain.setTipoImagen(entity.getTipoImagen());
        domain.setFechaCreacion(entity.getFechaCreacion());
        domain.setUsuarioCreacion(entity.getUsuarioCreacion());
        domain.setFechaActualizacion(entity.getFechaActualizacion());
        domain.setUsuarioActualizacion(entity.getUsuarioActualizacion());
        domain.setPersonaAdicional(entity.getPersonaAdicional());
        domain.setBase64(entity.getBase64()); // @Transient — para presentación
        return domain;
    }

    public AbImagenesEntity toEntity(AbImagen domain) {
        if (domain == null) return null;
        AbImagenesEntity entity = new AbImagenesEntity();

        // Mapeo del value object de dominio → PK embebida de JPA
        if (domain.getId() != null) {
            entity.setId(new AbImagenesPK(domain.getId().getPersona(), domain.getId().getCodigo()));
        }

        entity.setImagen(domain.getImagen());
        entity.setTipoImagen(domain.getTipoImagen());
        entity.setFechaCreacion(domain.getFechaCreacion());
        entity.setUsuarioCreacion(domain.getUsuarioCreacion());
        entity.setFechaActualizacion(domain.getFechaActualizacion());
        entity.setUsuarioActualizacion(domain.getUsuarioActualizacion());
        entity.setPersonaAdicional(domain.getPersonaAdicional());
        entity.setBase64(domain.getBase64());
        return entity;
    }
}
