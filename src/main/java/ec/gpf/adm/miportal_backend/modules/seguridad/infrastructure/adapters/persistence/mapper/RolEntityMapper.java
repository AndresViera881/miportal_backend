package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.Rol;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfRolesEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RolEntityMapper {
    public Rol toDomain(WfRolesEntity entity) {
        if (entity == null) return null;
        return new Rol(entity.getCodigo(), entity.getDescripcion());
    }

    public WfRolesEntity toEntity(Rol domain) {
        if (domain == null) return null;
        return new WfRolesEntity(domain.getCodigo(), domain.getDescripcion());
    }

    public List<Rol> toDomainList(List<WfRolesEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
