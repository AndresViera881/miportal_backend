package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablaPrestamos;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfTablaPrestamoResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfTablaPrestamosDtoMapper {
    public WfTablaPrestamoResponseDto toDto(WfTablaPrestamos d) {
        if (d == null) return null;

        return new WfTablaPrestamoResponseDto(
                d.getCodigo(),
                d.getMesesTrabajoDesde(),
                d.getMesesTrabajoHasta(),
                d.getMontoMaximo(),
                d.getTipo()
        );
    }

    public List<WfTablaPrestamoResponseDto> toDtoList(List<WfTablaPrestamos> list) {
        if (list == null) return List.of();

        return list.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
