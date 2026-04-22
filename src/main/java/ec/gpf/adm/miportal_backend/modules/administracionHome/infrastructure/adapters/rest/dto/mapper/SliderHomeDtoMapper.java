package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.rest.dto.mapper;

import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.SliderHome;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.rest.dto.response.SliderHomeResponseDto;
import org.springframework.stereotype.Component;

import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper entre SliderHome (dominio) y SliderHomeResponseDto (transporte REST).
 *
 * Responsabilidad: convertir byte[] imagen → Base64 String.
 * Esta transformación vive aquí (no en el dominio ni en el service)
 * porque es una preocupación de presentación HTTP.
 */
@Component
public class SliderHomeDtoMapper {

    public SliderHomeResponseDto toDto(SliderHome domain) {
        if (domain == null) return null;

        SliderHomeResponseDto dto = new SliderHomeResponseDto();
        dto.setCodigo(domain.getCodigo());
        dto.setDescripcion(domain.getDescripcion());
        dto.setActivo(domain.isActivo());
        dto.setUsuarioActualizacion(domain.getUsuarioActualizacion());
        dto.setFechaActualizacion(domain.getFechaActualizacion());

        // byte[] → Base64 (solo si hay imagen)
        if (domain.getImagen() != null && domain.getImagen().length > 0) {
            dto.setBase64Imagen(Base64.getEncoder().encodeToString(domain.getImagen()));
        }

        return dto;
    }

    public List<SliderHomeResponseDto> toDtoList(List<SliderHome> dominios) {
        if (dominios == null) return List.of();
        return dominios.stream()
                .filter(d -> d != null)
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
