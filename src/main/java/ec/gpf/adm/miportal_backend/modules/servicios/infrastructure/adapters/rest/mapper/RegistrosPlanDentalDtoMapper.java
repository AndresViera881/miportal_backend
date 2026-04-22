package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRegistrosPlanDental;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.RegistrosPlanDentalRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.RegistrosPlanDentalResponseDto;
import org.springframework.stereotype.Component;

@Component
public class RegistrosPlanDentalDtoMapper {

    public WfRegistrosPlanDental toDomain(Long codigoPersona, RegistrosPlanDentalRequest r) {
        WfRegistrosPlanDental d = new WfRegistrosPlanDental();
        d.setCodigoPersona(codigoPersona);
        d.setCodigoTipoPlan(r.getCodigoTipoPlan());
        d.setFechaInicio(r.getFechaInicio());
        d.setFechaFin(r.getFechaFin());
        d.setFechaActualizacion(r.getFechaActualizacion());
        d.setValorActual(r.getValorActual());
        d.setEstado(r.getEstado());
        return d;
    }

    public RegistrosPlanDentalResponseDto toDto(WfRegistrosPlanDental d) {
        RegistrosPlanDentalResponseDto dto = new RegistrosPlanDentalResponseDto();
        dto.setCodigoPersona(d.getCodigoPersona());
        dto.setCodigoTipoPlan(d.getCodigoTipoPlan());
        dto.setFechaInicio(d.getFechaInicio());
        dto.setFechaFin(d.getFechaFin());
        dto.setFechaActualizacion(d.getFechaActualizacion());
        dto.setValorActual(d.getValorActual());
        dto.setEstado(d.getEstado());
        return dto;
    }
}
