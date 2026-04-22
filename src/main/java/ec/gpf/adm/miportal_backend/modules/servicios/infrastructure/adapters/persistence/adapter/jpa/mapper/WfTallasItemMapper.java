package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallasItem;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTallasItemEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTallasItemPK;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfTallasItemMapper {
    public WfTallasItem toDomain(WfTallasItemEntity e) {
        if (e == null) return null;
        WfTallasItem d = new WfTallasItem();
        if (e.getId() != null) {
            ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallasItemPK pk =
                    new ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallasItemPK();
            pk.setCodigoItem(e.getId().getCodigoItem());
            pk.setCodigoTalla(e.getId().getCodigoTalla());
            d.setId(pk);
        }
        d.setPrecio(e.getPrecio());
        d.setNoDisponible(e.getNoDisponible());
        d.setCodigoJde(e.getCodigoJde());
        // La relación @ManyToOne wfTallas se ignora
        return d;
    }

    public WfTallasItemEntity toEntity(WfTallasItem d) {
        if (d == null) return null;
        WfTallasItemEntity e = new WfTallasItemEntity();
        if (d.getId() != null) {
            WfTallasItemPK pk = new WfTallasItemPK();
            pk.setCodigoItem(d.getId().getCodigoItem());
            pk.setCodigoTalla(d.getId().getCodigoTalla());
            e.setId(pk);
        }
        e.setPrecio(d.getPrecio());
        e.setNoDisponible(d.getNoDisponible());
        e.setCodigoJde(d.getCodigoJde());
        return e;
    }

    public List<WfTallasItem> toDomainList(List<WfTallasItemEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
