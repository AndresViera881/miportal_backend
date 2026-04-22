package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablaPrestamos;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTablaPrestamosEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfTablaPrestamosMapper {

    public WfTablaPrestamos toDomain(WfTablaPrestamosEntity e) {
        if (e == null) return null;
        WfTablaPrestamos d = new WfTablaPrestamos();
        d.setCodigo(e.getCodigo());
        d.setMesesTrabajoDesde(e.getMesesTrabajoDesde());
        d.setMesesTrabajoHasta(e.getMesesTrabajoHasta());
        d.setMontoMaximo(e.getMontoMaximo());
        d.setTipo(e.getTipo());
        return d;
    }

    public WfTablaPrestamosEntity toEntity(WfTablaPrestamos d) {
        if (d == null) return null;
        WfTablaPrestamosEntity e = new WfTablaPrestamosEntity();
        e.setCodigo(d.getCodigo());
        e.setMesesTrabajoDesde(d.getMesesTrabajoDesde());
        e.setMesesTrabajoHasta(d.getMesesTrabajoHasta());
        e.setMontoMaximo(d.getMontoMaximo());
        e.setTipo(d.getTipo());
        return e;
    }

    public List<WfTablaPrestamos> toDomainList(List<WfTablaPrestamosEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }

}
