package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.ParametroPortal;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request.ParametroPortalRequest;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response.ParametroPortalResponseDto;
import org.springframework.stereotype.Component;

@Component
public class ParametroPortalDtoMapper {

    public ParametroPortal toDomain(ParametroPortalRequest r) {
        ParametroPortal d = new ParametroPortal();
        d.setCodigoProceso(r.getCodigoProceso());
        d.setNombre(r.getNombre());
        d.setDescripcion(r.getDescripcion());
        d.setValor(r.getValor());
        d.setTipo(r.getTipo());
        d.setTexto(r.getTexto());
        return d;
    }

    public ParametroPortalResponseDto toDto(ParametroPortal d) {
        ParametroPortalResponseDto dto = new ParametroPortalResponseDto();
        dto.setCodigo(d.getCodigo());
        dto.setCodigoProceso(d.getCodigoProceso());
        dto.setNombre(d.getNombre());
        dto.setDescripcion(d.getDescripcion());
        dto.setValor(d.getValor());
        dto.setTipo(d.getTipo());
        dto.setTexto(d.getTexto());
        return dto;
    }
}
