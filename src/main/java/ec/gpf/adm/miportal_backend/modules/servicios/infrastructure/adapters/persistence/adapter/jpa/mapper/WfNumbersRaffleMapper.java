package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfNumbersRaffle;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfNumbersRaffleEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfNumbersRaffleMapper {

    public WfNumbersRaffle toDomain(WfNumbersRaffleEntity e) {
        if (e == null) return null;
        WfNumbersRaffle d = new WfNumbersRaffle();
        d.setCodigo(e.getCodigo());
        d.setCodigoPersona(e.getCodigoPersona());
        d.setCodigoSolicitud(e.getCodigoSolicitud());
        d.setEstado(e.getEstado());
        d.setUsuarioIngreso(e.getUsuarioIngreso());
        d.setUsuarioActualizacion(e.getUsuarioActualizacion());
        d.setFechaIngreso(e.getFechaIngreso());     // seteado por @PrePersist
        d.setFechaActualizacion(e.getFechaActualizacion());
        return d;
    }

    public WfNumbersRaffleEntity toEntity(WfNumbersRaffle d) {
        if (d == null) return null;
        WfNumbersRaffleEntity e = new WfNumbersRaffleEntity();
        e.setCodigo(d.getCodigo());
        e.setCodigoPersona(d.getCodigoPersona());
        e.setCodigoSolicitud(d.getCodigoSolicitud());
        e.setEstado(d.getEstado());
        e.setUsuarioIngreso(d.getUsuarioIngreso());
        e.setUsuarioActualizacion(d.getUsuarioActualizacion());
        // fechaIngreso NO se mapea: el @PrePersist de la entity la asigna automáticamente
        e.setFechaActualizacion(d.getFechaActualizacion());
        return e;
    }

    public List<WfNumbersRaffle> toDomainList(List<WfNumbersRaffleEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
