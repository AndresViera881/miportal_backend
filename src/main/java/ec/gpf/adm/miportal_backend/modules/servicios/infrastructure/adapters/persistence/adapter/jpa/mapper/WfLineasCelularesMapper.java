package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLineasCelulares;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfLineasCelularesEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfLineasCelularesMapper {

    public WfLineasCelulares toDomain(WfLineasCelularesEntity e) {
        if (e == null) return null;
        WfLineasCelulares d = new WfLineasCelulares();
        d.setCodigo(e.getCodigo());
        d.setNumeroLineas(e.getNumeroLineas());
        d.setValorDesde(e.getValorDesde());
        d.setValorHasta(e.getValorHasta());
        return d;
    }

    public WfLineasCelularesEntity toEntity(WfLineasCelulares d) {
        if (d == null) return null;
        WfLineasCelularesEntity e = new WfLineasCelularesEntity();
        e.setCodigo(d.getCodigo());
        e.setNumeroLineas(d.getNumeroLineas());
        e.setValorDesde(d.getValorDesde());
        e.setValorHasta(d.getValorHasta());
        return e;
    }

    public List<WfLineasCelulares> toDomainList(List<WfLineasCelularesEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
