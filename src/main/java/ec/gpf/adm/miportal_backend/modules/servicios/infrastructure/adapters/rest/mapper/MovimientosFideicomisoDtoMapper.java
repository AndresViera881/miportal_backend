package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfMovimientosFideicomiso;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.MovimientosFideicomisoResponseDto;
import org.springframework.stereotype.Component;

@Component
public class MovimientosFideicomisoDtoMapper {
    public MovimientosFideicomisoResponseDto toDto(WfMovimientosFideicomiso d) {
        MovimientosFideicomisoResponseDto dto = new MovimientosFideicomisoResponseDto();
        if (d.getId() != null) {
            dto.setCodigoPersona(d.getId().getCodigoPersona());
            dto.setCodigo(d.getId().getCodigo());
        }
        dto.setTipoMovimiento(d.getTipoMovimiento());
        dto.setValor(d.getValor());
        dto.setInteres(d.getInteres());
        dto.setSaldo(d.getSaldo());
        dto.setPrestamo(d.getPrestamo());
        dto.setFechaMovimiento(d.getFechaMovimiento());
        dto.setNombreUsuario(d.getNombreUsuario());
        return dto;
    }
}
