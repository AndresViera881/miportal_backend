package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.mappper;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.CatalogoRedesDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfClasificacionRedes;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfProveedorSalud;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfRedHospitalaria;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfTipoCentroSalud;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.request.CatalogoRequest;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.request.RedHospitalariaRequest;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.response.CatalogoItemResponseDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.response.CatalogoResponseDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.response.RedHospitalariaResponseDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.response.RedesHospitalariasResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper REST del módulo redesHospitalarias.
 *
 * Responsabilidades:
 *  1. Request → Domain  (entrada: construye dominio desde el request)
 *  2. Domain  → ResponseDto  (salida: convierte dominio en DTO REST)
 *  3. DTO aplicación → ResponseDto  (salida enriquecida de filtros/reporte)
 *  4. parseEstados(): "S,N" → List<String>  (centraliza la conversión)
 *
 * Posición en la arquitectura:
 *   [Request HTTP] → [Controller] → [DtoMapper] → [UseCase] → [Domain]
 *                                                     ↓
 *   [Response HTTP] ← [Controller] ← [DtoMapper] ← [Domain/AppDto]
 */
@Component
public class RedesHospitalariasDtoMapper {
    // ── Request → Domain ──────────────────────────────────────────────────

    /**
     * Construye WfRedHospitalaria desde el request de guardar.
     */
    public WfRedHospitalaria toDomain(RedHospitalariaRequest request) {
        if (request == null) return null;
        WfRedHospitalaria domain = new WfRedHospitalaria();
        domain.setCodigoProveedor(request.getCodigoProveedor());
        domain.setCodigoClasificacion(request.getCodigoClasificacion());
        domain.setCodigoTipo(request.getCodigoTipo());
        domain.setCodigoProvincia(request.getCodigoProvincia());
        domain.setCiudad(request.getCiudad());
        domain.setNombre(request.getNombre());
        domain.setDireccion(request.getDireccion());
        domain.setTelefono(request.getTelefono());
        domain.setActivo(request.getActivo());
        domain.setUsuarioActualizacion(request.getUsuarioActualizacion());
        return domain;
    }

    /**
     * Aplica los campos del request sobre un dominio existente (para actualizar).
     */
    public WfRedHospitalaria applyUpdate(RedHospitalariaRequest request, WfRedHospitalaria existente) {
        if (request == null || existente == null) return existente;
        existente.setCodigoProveedor(request.getCodigoProveedor());
        existente.setCodigoClasificacion(request.getCodigoClasificacion());
        existente.setCodigoTipo(request.getCodigoTipo());
        existente.setCodigoProvincia(request.getCodigoProvincia());
        existente.setCiudad(request.getCiudad());
        existente.setNombre(request.getNombre());
        existente.setDireccion(request.getDireccion());
        existente.setTelefono(request.getTelefono());
        existente.setActivo(request.getActivo());
        existente.setUsuarioActualizacion(request.getUsuarioActualizacion());
        return existente;
    }

    /** Construye WfClasificacionRedes desde CatalogoRequest. */
    public WfClasificacionRedes toClasificacionDomain(CatalogoRequest request) {
        if (request == null) return null;
        WfClasificacionRedes domain = new WfClasificacionRedes();
        domain.setNombre(request.getNombre());
        domain.setComentario(request.getComentario());
        domain.setActivo(request.getActivo());
        domain.setUsuarioActualizacion(request.getUsuarioActualizacion());
        return domain;
    }

    public WfClasificacionRedes applyUpdateClasificacion(CatalogoRequest request, WfClasificacionRedes existente) {
        if (request == null || existente == null) return existente;
        existente.setNombre(request.getNombre());
        existente.setComentario(request.getComentario());
        existente.setActivo(request.getActivo());
        existente.setUsuarioActualizacion(request.getUsuarioActualizacion());
        return existente;
    }

    /** Construye WfProveedorSalud desde CatalogoRequest. */
    public WfProveedorSalud toProveedorDomain(CatalogoRequest request) {
        if (request == null) return null;
        WfProveedorSalud domain = new WfProveedorSalud();
        domain.setNombre(request.getNombre());
        domain.setDireccion(request.getDireccion());
        domain.setTelefono(request.getTelefono());
        domain.setComentario(request.getComentario());
        domain.setActivo(request.getActivo());
        domain.setUsuarioActualizacion(request.getUsuarioActualizacion());
        return domain;
    }

    public WfProveedorSalud applyUpdateProveedor(CatalogoRequest request, WfProveedorSalud existente) {
        if (request == null || existente == null) return existente;
        existente.setNombre(request.getNombre());
        existente.setDireccion(request.getDireccion());
        existente.setTelefono(request.getTelefono());
        existente.setComentario(request.getComentario());
        existente.setActivo(request.getActivo());
        existente.setUsuarioActualizacion(request.getUsuarioActualizacion());
        return existente;
    }

    /** Construye WfTipoCentroSalud desde CatalogoRequest. */
    public WfTipoCentroSalud toTipoCentroDomain(CatalogoRequest request) {
        if (request == null) return null;
        WfTipoCentroSalud domain = new WfTipoCentroSalud();
        domain.setNombre(request.getNombre());
        domain.setComentario(request.getComentario());
        domain.setActivo(request.getActivo());
        domain.setUsuarioActualizacion(request.getUsuarioActualizacion());
        return domain;
    }

    public WfTipoCentroSalud applyUpdateTipoCentro(CatalogoRequest request, WfTipoCentroSalud existente) {
        if (request == null || existente == null) return existente;
        existente.setNombre(request.getNombre());
        existente.setComentario(request.getComentario());
        existente.setActivo(request.getActivo());
        existente.setUsuarioActualizacion(request.getUsuarioActualizacion());
        return existente;
    }

    // ── Domain → ResponseDto ──────────────────────────────────────────────

    /** WfRedHospitalaria → RedHospitalariaResponseDto */
    public RedHospitalariaResponseDto toResponseDto(WfRedHospitalaria domain) {
        if (domain == null) return null;
        RedHospitalariaResponseDto dto = new RedHospitalariaResponseDto();
        dto.setCodigo(domain.getCodigo());
        dto.setCodigoProveedor(domain.getCodigoProveedor());
        dto.setCodigoClasificacion(domain.getCodigoClasificacion());
        dto.setCodigoTipo(domain.getCodigoTipo());
        dto.setCodigoProvincia(domain.getCodigoProvincia());
        dto.setCiudad(domain.getCiudad());
        dto.setNombre(domain.getNombre());
        dto.setDireccion(domain.getDireccion());
        dto.setTelefono(domain.getTelefono());
        dto.setActivo(domain.getActivo());
        dto.setUsuarioActualizacion(domain.getUsuarioActualizacion());
        dto.setFechaActualizacion(domain.getFechaActualizacion());
        return dto;
    }

    /** WfClasificacionRedes / WfTipoCentroSalud → CatalogoResponseDto */
    public CatalogoResponseDto toClasificacionResponseDto(WfClasificacionRedes domain) {
        if (domain == null) return null;
        CatalogoResponseDto dto = new CatalogoResponseDto();
        dto.setCodigo(domain.getCodigo());
        dto.setNombre(domain.getNombre());
        dto.setComentario(domain.getComentario());
        dto.setActivo(domain.getActivo());
        dto.setUsuarioActualizacion(domain.getUsuarioActualizacion());
        dto.setFechaActualizacion(domain.getFechaActualizacion());
        return dto;
    }

    public CatalogoResponseDto toProveedorResponseDto(WfProveedorSalud domain) {
        if (domain == null) return null;
        CatalogoResponseDto dto = new CatalogoResponseDto();
        dto.setCodigo(domain.getCodigo());
        dto.setNombre(domain.getNombre());
        dto.setDireccion(domain.getDireccion());
        dto.setTelefono(domain.getTelefono());
        dto.setComentario(domain.getComentario());
        dto.setActivo(domain.getActivo());
        dto.setUsuarioActualizacion(domain.getUsuarioActualizacion());
        dto.setFechaActualizacion(domain.getFechaActualizacion());
        return dto;
    }

    public CatalogoResponseDto toTipoCentroResponseDto(WfTipoCentroSalud domain) {
        if (domain == null) return null;
        CatalogoResponseDto dto = new CatalogoResponseDto();
        dto.setCodigo(domain.getCodigo());
        dto.setNombre(domain.getNombre());
        dto.setComentario(domain.getComentario());
        dto.setActivo(domain.getActivo());
        dto.setUsuarioActualizacion(domain.getUsuarioActualizacion());
        dto.setFechaActualizacion(domain.getFechaActualizacion());
        return dto;
    }

    // ── AppDto → ResponseDto (listados enriquecidos) ─────────────────────

    /** RedesHospitalariasDto (app) → RedesHospitalariasResponseDto (REST) */
    public RedesHospitalariasResponseDto toRedesResponseDto(RedesHospitalariasDto dto) {
        if (dto == null) return null;
        RedesHospitalariasResponseDto response = new RedesHospitalariasResponseDto();
        response.setCodigo(dto.getCodigo());
        response.setCodigoProveedor(dto.getCodigoProveedor());
        response.setCodigoClasificacion(dto.getCodigoClasificacion());
        response.setCodigoTipo(dto.getCodigoTipo());
        response.setCodigoProvincia(dto.getCodigoProvincia());
        response.setNombreProveedor(dto.getNombreProveedor());
        response.setNombreClasificacion(dto.getNombreClasificacion());
        response.setNombreTipo(dto.getNombreTipo());
        response.setNombreProvincia(dto.getNombreProvincia());
        response.setCiudad(dto.getCiudad());
        response.setNombre(dto.getNombre());
        response.setDireccion(dto.getDireccion());
        response.setTelefono(dto.getTelefono());
        response.setActivo(dto.getActivo());
        response.setComentario(dto.getComentario());
        response.setUsuarioActualizacion(dto.getUsuarioActualizacion());
        response.setFechaActualizacion(dto.getFechaActualizacion());
        return response;
    }

    public Page<RedesHospitalariasResponseDto> toRedesResponseDtoPage(Page<RedesHospitalariasDto> page) {
        return page.map(this::toRedesResponseDto);
    }

    public List<RedesHospitalariasResponseDto> toRedesResponseDtoList(List<RedesHospitalariasDto> list) {
        if (list == null) return List.of();
        return list.stream().filter(d -> d != null)
                .map(this::toRedesResponseDto).collect(Collectors.toList());
    }

    /** CatalogoRedesDto (app) → CatalogoItemResponseDto (REST) */
    public CatalogoItemResponseDto toCatalogoItemDto(CatalogoRedesDto dto) {
        if (dto == null) return null;
        return new CatalogoItemResponseDto(dto.getCodigo(), dto.getNombre());
    }

    public List<CatalogoItemResponseDto> toCatalogoItemDtoList(List<CatalogoRedesDto> list) {
        if (list == null) return List.of();
        return list.stream().filter(d -> d != null)
                .map(this::toCatalogoItemDto).collect(Collectors.toList());
    }

    // ── Helper ────────────────────────────────────────────────────────────

    /**
     * Convierte "S,N" → ["S","N"]. Centraliza la lógica que antes
     * estaba duplicada en los 4 controllers.
     */
    public List<String> parseEstados(String estados) {
        if (estados == null || estados.isBlank()) return List.of("S", "N");
        return Arrays.stream(estados.split(","))
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .collect(Collectors.toList());
    }
}
