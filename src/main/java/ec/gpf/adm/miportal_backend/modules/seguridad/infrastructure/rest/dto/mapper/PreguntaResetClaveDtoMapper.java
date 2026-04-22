package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.PreguntaSeguridadDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.PreguntaResetClave;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response.PreguntaResetClaveResponseDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response.PreguntaSeguridadResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PreguntaResetClaveDtoMapper {
    // ── PreguntaResetClave → PreguntaResetClaveResponseDto ───────────────
    // Usado en: GET /api/respuestasResetClave/preguntasCatalogo

    public PreguntaResetClaveResponseDto toDto(PreguntaResetClave domain) {
        if (domain == null) return null;

        PreguntaResetClaveResponseDto dto = new PreguntaResetClaveResponseDto();
        dto.setCodigo(domain.getCodigo());
        dto.setTextoPregunta(domain.getTextoPregunta());
        dto.setTipoDato(domain.getTipoDato());
        dto.setNumeroPregunta(domain.getNumeroPregunta());
        return dto;
    }

    public List<PreguntaResetClaveResponseDto> toDtoList(List<PreguntaResetClave> list) {
        if (list == null) return List.of();
        return list.stream()
                .filter(d -> d != null)
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // ── PreguntaSeguridadDto → PreguntaSeguridadResponseDto ──────────────
    // Usado en: GET /api/respuestasResetClave/listarPreguntasUsuario/{nombreUsuario}

    /**
     * Convierte el DTO de aplicación en DTO de respuesta REST.
     * valorTexto se OMITE intencionalmente — no se debe exponer
     * la respuesta del usuario al frontend por seguridad.
     */
    public PreguntaSeguridadResponseDto toPreguntaSeguridadDto(PreguntaSeguridadDto src) {
        if (src == null) return null;

        PreguntaSeguridadResponseDto dto = new PreguntaSeguridadResponseDto();
        dto.setCodigo(src.getCodigo());
        dto.setCodigoPregunta(src.getCodigoPregunta());
        dto.setTextoPregunta(src.getTextoPregunta());
        dto.setTipoDato(src.getTipoDato());
        // valorTexto omitido — seguridad
        return dto;
    }

    public List<PreguntaSeguridadResponseDto> toPreguntaResponseDtoList(
            List<PreguntaSeguridadDto> list) {
        if (list == null) return List.of();
        return list.stream()
                .filter(d -> d != null)
                .map(this::toPreguntaSeguridadDto)
                .collect(Collectors.toList());
    }
}
