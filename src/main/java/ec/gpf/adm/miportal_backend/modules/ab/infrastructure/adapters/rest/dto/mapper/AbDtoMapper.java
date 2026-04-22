package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.rest.dto.mapper;

import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbCargaNomina;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagen;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagenId;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbPersona;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.rest.dto.request.GuardarImagenRequest;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.rest.dto.response.AbCargaNominaResponseDto;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.rest.dto.response.AbImagenResponseDto;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.rest.dto.response.AbPersonaResponseDto;
import org.springframework.stereotype.Component;

import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper REST del módulo ab.
 * Convierte entre domain models y los DTOs de la capa REST.
 */
@Component
public class AbDtoMapper {
    // ── AbPersona ───────────────────────────────────────────────────────────

    public AbPersonaResponseDto toDto(AbPersona d) {
        if (d == null) return null;
        AbPersonaResponseDto dto = new AbPersonaResponseDto();
        dto.setCodigo(d.getCodigo());
        dto.setTipoPersona(d.getTipoPersona());
        dto.setTipoIdentificacion(d.getTipoIdentificacion());
        dto.setIdentificacion(d.getIdentificacion());
        dto.setPrimerApellido(d.getPrimerApellido());
        dto.setSegundoApellido(d.getSegundoApellido());
        dto.setPrimerNombre(d.getPrimerNombre());
        dto.setSegundoNombre(d.getSegundoNombre());
        dto.setNombreComercial(d.getNombreComercial());
        dto.setRazonSocial(d.getRazonSocial());
        dto.setTercero(d.getTercero());
        dto.setSexo(d.getSexo());
        dto.setEstadoCivil(d.getEstadoCivil());
        return dto;
    }

    public List<AbPersonaResponseDto> toDtoPersonaList(List<AbPersona> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }

    // ── AbCargaNomina ───────────────────────────────────────────────────────

    public AbCargaNominaResponseDto toDto(AbCargaNomina d) {
        if (d == null) return null;
        AbCargaNominaResponseDto dto = new AbCargaNominaResponseDto();
        // PK compuesto aplanado
        if (d.getId() != null) {
            dto.setCodigo(d.getId().getCodigo());
            dto.setPersona(d.getId().getPersona());
        }
        dto.setTipoIdentificacion(d.getTipoIdentificacion());
        dto.setIdentificacion(d.getIdentificacion());
        dto.setParentesco(d.getParentesco());
        dto.setTipoRelacion(d.getTipoRelacion());
        dto.setNombre(d.getNombre());
        dto.setPrimerApellido(d.getPrimerApellido());
        dto.setSegundoApellido(d.getSegundoApellido());
        dto.setPrimerNombre(d.getPrimerNombre());
        dto.setSegundoNombre(d.getSegundoNombre());
        dto.setFechaNacimiento(d.getFechaNacimiento());
        dto.setSexo(d.getSexo());
        dto.setEstudios(d.getEstudios());
        dto.setDiscapacidad(d.getDiscapacidad());
        dto.setNumeroCarnetConadis(d.getNumeroCarnetConadis());
        dto.setTipoDiscapacidad(d.getTipo_discapacidad());
        dto.setTipoEstudio(d.getTipoEstudio());
        dto.setUsuario(d.getUsuario());
        dto.setFecha(d.getFecha());
        dto.setCarga(d.getCarga());
        dto.setObservaciones(d.getObservaciones());
        dto.setFechaCaducidadConadis(d.getFechaCaducidadConadis());
        dto.setPorcentajeDiscapacidad(d.getPorcentajeDiscapacidad());
        return dto;
    }

    public List<AbCargaNominaResponseDto> toDtoCargaList(List<AbCargaNomina> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }

    // ── AbImagen ─────────────────────────────────────────────────────────────

    public AbImagenResponseDto toDto(AbImagen d) {
        if (d == null) return null;
        AbImagenResponseDto dto = new AbImagenResponseDto();
        if (d.getId() != null) {
            dto.setPersona(d.getId().getPersona());
            dto.setCodigo(d.getId().getCodigo());
        }
        dto.setImagen(d.getImagen());
        dto.setTipoImagen(d.getTipoImagen());
        dto.setFechaCreacion(d.getFechaCreacion());
        dto.setUsuarioCreacion(d.getUsuarioCreacion());
        dto.setFechaActualizacion(d.getFechaActualizacion());
        dto.setUsuarioActualizacion(d.getUsuarioActualizacion());
        dto.setPersonaAdicional(d.getPersonaAdicional());
        return dto;
    }

    /**
     * Convierte un GuardarImagenRequest al domain model AbImagen.
     * Decodifica el base64 (formato data:image/...;base64,DATA) al byte[].
     */
    public AbImagen toDomain(GuardarImagenRequest r) {
        if (r == null) return null;
        AbImagen d = new AbImagen();
        d.setId(new AbImagenId(r.getPersona(), r.getCodigo()));
        d.setTipoImagen(r.getTipoImagen());
        d.setUsuarioCreacion(r.getUsuarioCreacion());
        if (r.getBase64() != null && r.getBase64().contains(",")) {
            String[] parts = r.getBase64().split(",");
            d.setImagen(Base64.getDecoder().decode(parts[1]));
        }
        return d;
    }
}
