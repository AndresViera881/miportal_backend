package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallas;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.WfTallasRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfTallasResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WfTallasDtoMapper {
    // DOMAIN → DTO
    public WfTallasResponseDto toDto(WfTallas d) {
        if (d == null) return null;

        return new WfTallasResponseDto(
                d.getCodigo(),
                d.getDescripcion(),
                d.getActivo()
        );
    }

    // REQUEST → DOMAIN
    public WfTallas toDomain(WfTallasRequest r) {
        if (r == null) return null;

        WfTallas d = new WfTallas();
        d.setCodigo(r.getCodigo());
        d.setDescripcion(r.getDescripcion());
        d.setActivo(r.getActivo());
        return d;
    }

    public List<WfTallasResponseDto> toDtoList(List<WfTallas> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDto).toList();
    }
}
