package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.Aplicacion;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfAplicacionesEntity;
import org.springframework.stereotype.Component;

@Component
public class AplicacionEntityMapper {
    public Aplicacion toDomain(WfAplicacionesEntity entity) {
        if (entity == null) return null;
        Aplicacion domain = new Aplicacion();
        domain.setCodigo(entity.getCodigo());
        domain.setDescripcion(entity.getDescripcion());
        domain.setEjecutable(entity.getEjecutable());
        domain.setUrl(entity.getUrl());
        domain.setSistema(entity.getSistema());
        // @Transient menus no se mapean aquí — se cargan por separado si se necesitan
        return domain;
    }

    public WfAplicacionesEntity toEntity(Aplicacion domain) {
        if (domain == null) return null;
        WfAplicacionesEntity entity = new WfAplicacionesEntity();
        entity.setCodigo(domain.getCodigo());
        entity.setDescripcion(domain.getDescripcion());
        entity.setEjecutable(domain.getEjecutable());
        entity.setUrl(domain.getUrl());
        entity.setSistema(domain.getSistema());
        return entity;
    }
}
