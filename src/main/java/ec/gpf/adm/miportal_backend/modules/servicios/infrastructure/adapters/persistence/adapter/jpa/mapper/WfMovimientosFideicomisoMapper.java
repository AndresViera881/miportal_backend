package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;


import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfMovimientosFideicomiso;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfMovimientosFideicomisoEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfMovimientosFideicomisoPK;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfMovimientosFideicomisoMapper {

    public WfMovimientosFideicomiso toDomain(WfMovimientosFideicomisoEntity e) {
        if (e == null) return null;
        WfMovimientosFideicomiso d = new WfMovimientosFideicomiso();
        if (e.getId() != null) {
            ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfMovimientosFideicomisoPK pk =
                    new ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfMovimientosFideicomisoPK();
            pk.setCodigoPersona(e.getId().getCodigoPersona());
            pk.setCodigo(e.getId().getCodigo());
            d.setId(pk);
        }
        d.setTipoMovimiento(e.getTipoMovimiento());
        d.setValor(e.getValor());
        d.setInteres(e.getInteres());
        d.setSaldo(e.getSaldo());
        d.setPrestamo(e.getPrestamo());
        d.setFechaMovimiento(e.getFechaMovimiento());
        d.setNombreUsuario(e.getNombreUsuario());
        return d;
    }

    public WfMovimientosFideicomisoEntity toEntity(WfMovimientosFideicomiso d) {
        if (d == null) return null;
        WfMovimientosFideicomisoEntity e = new WfMovimientosFideicomisoEntity();
        if (d.getId() != null) {
            WfMovimientosFideicomisoPK pk = new WfMovimientosFideicomisoPK();
            pk.setCodigoPersona(d.getId().getCodigoPersona());
            pk.setCodigo(d.getId().getCodigo());
            e.setId(pk);
        }
        e.setTipoMovimiento(d.getTipoMovimiento());
        e.setValor(d.getValor());
        e.setInteres(d.getInteres());
        e.setSaldo(d.getSaldo());
        e.setPrestamo(d.getPrestamo());
        e.setFechaMovimiento(d.getFechaMovimiento());
        e.setNombreUsuario(d.getNombreUsuario());
        return e;
    }

    public List<WfMovimientosFideicomiso> toDomainList(List<WfMovimientosFideicomisoEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
