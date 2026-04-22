package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.OpcionMenu;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfOpcionesMenuEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OpcionMenuEntityMapper {
    private final RolEntityMapper rolMapper;

    public OpcionMenuEntityMapper(RolEntityMapper rolMapper) {
        this.rolMapper = rolMapper;
    }

    public OpcionMenu toDomain(WfOpcionesMenuEntity entity) {
        if (entity == null) return null;
        OpcionMenu domain = new OpcionMenu();
        domain.setCodigo(entity.getCodigo());
        domain.setCodigoPadre(entity.getCodigoPadre());
        domain.setCodigoAplicacion(entity.getCodigoAplicacion());
        domain.setDescripcion(entity.getDescripcion());
        domain.setEjecutable(entity.getEjecutable());
        domain.setUrl(entity.getUrl());
        domain.setOrden(entity.getOrden());
        domain.setRoles(rolMapper.toDomainList(entity.getRoles()));
        // Hijos: mapeo recursivo solo si la colección fue cargada (evita LazyInitializationException)
        if (entity.getOpcionesMenu() != null) {
            domain.setOpcionesHijo(entity.getOpcionesMenu().stream()
                    .map(this::toDomain)
                    .collect(Collectors.toList()));
        }
        return domain;
    }

    public List<OpcionMenu> toDomainList(List<WfOpcionesMenuEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
