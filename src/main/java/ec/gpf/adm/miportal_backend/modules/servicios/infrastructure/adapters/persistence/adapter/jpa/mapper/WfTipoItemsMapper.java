package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTipoItems;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTipoItemsEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfTipoItemsMapper {
    public WfTipoItems toDomain(WfTipoItemsEntity e) {
        if (e == null) return null;
        WfTipoItems d = new WfTipoItems();
        d.setCodigo(e.getCodigo());
        d.setDescripcion(e.getDescripcion());
        return d;
    }

    public WfTipoItemsEntity toEntity(WfTipoItems d) {
        if (d == null) return null;
        WfTipoItemsEntity e = new WfTipoItemsEntity();
        e.setCodigo(d.getCodigo());
        e.setDescripcion(d.getDescripcion());
        return e;
    }

    public List<WfTipoItems> toDomainList(List<WfTipoItemsEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
