package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelulares;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.CelularRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.CelularResponseDto;
import org.springframework.stereotype.Component;

import java.util.Base64;

@Component
public class CelularDtoMapper {
    public WfCelulares toDomain(CelularRequest r) {
        WfCelulares d = new WfCelulares();
        d.setDescripcion(r.getDescripcion());
        d.setActivo(r.getActivo());
        if (r.getBase64() != null) {
            String[] parts = r.getBase64().split(",");
            d.setImagen(Base64.getDecoder().decode(parts[1]));
        }
        return d;
    }

    public CelularResponseDto toDto(WfCelulares d) {
        CelularResponseDto dto = new CelularResponseDto();
        dto.setCodigo(d.getCodigo());
        dto.setDescripcion(d.getDescripcion());
        dto.setActivo(d.getActivo());
        return dto;
    }
}
