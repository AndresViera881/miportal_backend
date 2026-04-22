package ec.gpf.adm.miportal_backend.modules.administracionHome.application.mapper;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.DivisionHomeRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.DivisionHomeResponseDto;
import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.DivisionHome;
import org.springframework.stereotype.Component;

@Component
public class DivisionHomeMapper {
    /** Domain → ResponseDto */
    public DivisionHomeResponseDto toResponse(DivisionHome domain) {
        DivisionHomeResponseDto dto = new DivisionHomeResponseDto();
        dto.setCodigo(domain.getCodigo());
        dto.setNombre(domain.getNombre());
        dto.setComentario(domain.getComentario());
        dto.setActivo(domain.isActivo());
        dto.setUsuarioActualizacion(domain.getUsuarioActualizacion());
        dto.setFechaActualizacion(domain.getFechaActualizacion());
        return dto;
    }

    /** Request → Domain */
    public DivisionHome toDomain(DivisionHomeRequest request) {
        DivisionHome domain = new DivisionHome();
        domain.setNombre(request.getNombre());
        domain.setComentario(request.getComentario());
        domain.setActivo("S".equalsIgnoreCase(request.getActivo())); // "S"/"N" → boolean
        return domain;
    }
}
