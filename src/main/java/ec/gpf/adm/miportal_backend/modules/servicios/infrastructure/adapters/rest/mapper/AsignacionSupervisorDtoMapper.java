package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfAsignacionSupervisor;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.AsignacionSupervisorRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.AsignacionSupervisorResponseDto;
import org.springframework.stereotype.Component;

@Component
public class AsignacionSupervisorDtoMapper {
    public WfAsignacionSupervisor toDomain(AsignacionSupervisorRequest r) {
        WfAsignacionSupervisor d = new WfAsignacionSupervisor();
        d.setSupervisorActual(r.getSupervisorActual());
        d.setSupervisorTemporal(r.getSupervisorTemporal());
        d.setMotivo(r.getMotivo());
        d.setActivo(r.getActivo());
        d.setFechaAsignacion(r.getFechaAsignacion());
        d.setFechaFinalizacion(r.getFechaFinalizacion());
        d.setAsignador(r.getAsignador());
        return d;
    }

    public AsignacionSupervisorResponseDto toDto(WfAsignacionSupervisor d) {
        AsignacionSupervisorResponseDto dto = new AsignacionSupervisorResponseDto();
        dto.setCodigo(d.getCodigo());
        dto.setSupervisorActual(d.getSupervisorActual());
        dto.setSupervisorTemporal(d.getSupervisorTemporal());
        dto.setMotivo(d.getMotivo());
        dto.setActivo(d.getActivo());
        dto.setFechaAsignacion(d.getFechaAsignacion());
        dto.setFechaFinalizacion(d.getFechaFinalizacion());
        dto.setAsignador(d.getAsignador());
        return dto;
    }
}
