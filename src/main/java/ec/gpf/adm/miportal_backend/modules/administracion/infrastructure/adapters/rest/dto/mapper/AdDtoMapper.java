package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.mapper;

import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdProvincia;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdSucursal;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.EmpresaActiva;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.response.AdEmpresaResponseDto;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.response.AdProvinciaResponseDto;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.response.AdSucursalResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper entre modelos de dominio y DTOs de respuesta REST.
 *
 * Posición en la arquitectura hexagonal:
 *
 *   [UseCase] → retorna dominio
 *       ↓
 *   [AdDtoMapper] → dominio → DTO
 *       ↓
 *   [Controller] → serializa DTO como JSON
 *
 * Solo convierte dominio → DTO (dirección salida).
 * No contiene lógica de negocio.
 */

@Component
public class AdDtoMapper {
    // ── EmpresaActiva → AdEmpresaResponseDto ─────────────────────────────────

    public AdEmpresaResponseDto toEmpresaDto(EmpresaActiva domain) {
        if (domain == null) return null;
        return new AdEmpresaResponseDto(
                domain.getCodigoEmpresa(),
                domain.getFarmacias(),
                domain.getEmpresaNomina(),
                domain.getNombreEmpresa(),
                domain.getTipoEmpresa(),
                domain.getRazonSocial()
        );
    }

    public List<AdEmpresaResponseDto> toEmpresaDtoList(List<EmpresaActiva> dominios) {
        if (dominios == null) return List.of();
        return dominios.stream()
                .filter(d -> d != null)
                .map(this::toEmpresaDto)
                .collect(Collectors.toList());
    }

    // ── AdProvincia → AdProvinciaResponseDto ─────────────────────────────────

    public AdProvinciaResponseDto toProvinciaDto(AdProvincia domain) {
        if (domain == null) return null;
        return new AdProvinciaResponseDto(
                domain.getCodigo(),
                domain.getNombre()
        );
    }

    public List<AdProvinciaResponseDto> toProvinciaDtoList(List<AdProvincia> dominios) {
        if (dominios == null) return List.of();
        return dominios.stream()
                .filter(d -> d != null)
                .map(this::toProvinciaDto)
                .collect(Collectors.toList());
    }

    // ── AdSucursal → AdSucursalResponseDto ───────────────────────────────────

    public AdSucursalResponseDto toSucursalDto(AdSucursal domain) {
        if (domain == null) return null;
        return new AdSucursalResponseDto(
                domain.getCodigo(),
                domain.getNombre(),
                domain.getEmpresa(),
                domain.getInstalaRRHH(),
                domain.getCampo7()
        );
    }

    public List<AdSucursalResponseDto> toSucursalDtoList(List<AdSucursal> dominios) {
        if (dominios == null) return List.of();
        return dominios.stream()
                .filter(d -> d != null)
                .map(this::toSucursalDto)
                .collect(Collectors.toList());
    }
}
