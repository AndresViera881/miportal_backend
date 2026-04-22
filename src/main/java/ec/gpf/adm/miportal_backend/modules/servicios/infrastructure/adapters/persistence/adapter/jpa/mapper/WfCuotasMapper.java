package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCuotas;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCuotasEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCuotasPK;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfCuotasMapper {
    public WfCuotas toDomain(WfCuotasEntity e) {
        if (e == null) return null;
        WfCuotas d = new WfCuotas();
        if (e.getId() != null) {
            ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCuotasPK pk =
                    new ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCuotasPK();
            pk.setCodigoProceso(e.getId().getCodigoProceso());
            pk.setCodigo(e.getId().getCodigo());
            d.setId(pk);
        }
        d.setNumeroCuotas(e.getNumeroCuotas());
        d.setValorDesde(e.getValorDesde());
        d.setValorHasta(e.getValorHasta());
        return d;
    }

    public WfCuotasEntity toEntity(WfCuotas d) {
        if (d == null) return null;
        WfCuotasEntity e = new WfCuotasEntity();
        if (d.getId() != null) {
            WfCuotasPK pk = new WfCuotasPK();
            pk.setCodigoProceso(d.getId().getCodigoProceso());
            pk.setCodigo(d.getId().getCodigo());
            e.setId(pk);
        }
        e.setNumeroCuotas(d.getNumeroCuotas());
        e.setValorDesde(d.getValorDesde());
        e.setValorHasta(d.getValorHasta());
        return e;
    }

    public List<WfCuotas> toDomainList(List<WfCuotasEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
