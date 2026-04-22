package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRangosPermitidosRifa;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfRangosPermitidosRifaEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfRangosPermitidosRifaMapper {
    public WfRangosPermitidosRifa toDomain(WfRangosPermitidosRifaEntity e) {
        if (e == null) return null;
        WfRangosPermitidosRifa d = new WfRangosPermitidosRifa();
        d.setCodigo(e.getCodigo());
        d.setCantidadBoletos(e.getCantidadBoletos());
        d.setValorDesde(e.getValorDesde());
        d.setValorHasta(e.getValorHasta());
        return d;
    }

    public WfRangosPermitidosRifaEntity toEntity(WfRangosPermitidosRifa d) {
        if (d == null) return null;
        WfRangosPermitidosRifaEntity e = new WfRangosPermitidosRifaEntity();
        e.setCodigo(d.getCodigo());
        e.setCantidadBoletos(d.getCantidadBoletos());
        e.setValorDesde(d.getValorDesde());
        e.setValorHasta(d.getValorHasta());
        return e;
    }

    public List<WfRangosPermitidosRifa> toDomainList(List<WfRangosPermitidosRifaEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
