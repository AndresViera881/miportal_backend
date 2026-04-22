package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfAsignacionSupervisor;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfAsignacionSupervisorEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfAsignacionSupervisorMapper {
    public WfAsignacionSupervisor toDomain(WfAsignacionSupervisorEntity e) {
        if (e == null) return null;
        WfAsignacionSupervisor d = new WfAsignacionSupervisor();
        d.setCodigo(e.getCodigo());
        d.setSupervisorActual(e.getSupervisorActual());
        d.setSupervisorTemporal(e.getSupervisorTemporal());
        d.setMotivo(e.getMotivo());
        d.setActivo(e.getActivo());
        d.setFechaAsignacion(e.getFechaAsignacion()); // seteada por @PrePersist
        d.setFechaFinalizacion(e.getFechaFinalizacion());
        d.setAsignador(e.getAsignador());
        return d;
    }

    public WfAsignacionSupervisorEntity toEntity(WfAsignacionSupervisor d) {
        if (d == null) return null;
        WfAsignacionSupervisorEntity e = new WfAsignacionSupervisorEntity();
        e.setCodigo(d.getCodigo());
        e.setSupervisorActual(d.getSupervisorActual());
        e.setSupervisorTemporal(d.getSupervisorTemporal());
        e.setMotivo(d.getMotivo());
        e.setActivo(d.getActivo());
        // fechaAsignacion NO se mapea: @PrePersist la asigna automáticamente al insertar
        e.setFechaFinalizacion(d.getFechaFinalizacion());
        e.setAsignador(d.getAsignador());
        return e;
    }

    public List<WfAsignacionSupervisor> toDomainList(List<WfAsignacionSupervisorEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
