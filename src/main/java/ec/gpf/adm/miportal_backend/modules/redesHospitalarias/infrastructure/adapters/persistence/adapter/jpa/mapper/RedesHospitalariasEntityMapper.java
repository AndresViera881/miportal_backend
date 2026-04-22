package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.CatalogoRedesDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfClasificacionRedes;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfProveedorSalud;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfRedHospitalaria;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfTipoCentroSalud;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.projection.CatalogoRedesResponse;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.projection.RedesHospitalariasFiltroResponse;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.projection.RedesHospitalariasResponse;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.entity.WfClasificacionRedesEntity;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.entity.WfProveedoresSaludEntity;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.entity.WfRedesHospitalariasEntity;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.entity.WfTipoCentrosSaludEntity;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper único para todo el módulo redesHospitalarias.
 * Cubre 4 entidades, 2 projections y sus respectivos DTOs.
 * Se consolida en un solo componente porque las 4 entidades
 * comparten el mismo patrón de campos (codigo, nombre, activo,
 * usuarioActualizacion, fechaActualizacion).
 */
@Component
public class RedesHospitalariasEntityMapper {

    // ── ClasificacionRedes ─────────────────────────────────────────────────

    public WfClasificacionRedes toDomain(WfClasificacionRedesEntity entity) {
        if (entity == null) return null;
        WfClasificacionRedes domain = new WfClasificacionRedes();
        domain.setCodigo(entity.getCodigo());
        domain.setNombre(entity.getNombre());
        domain.setComentario(entity.getComentario());
        domain.setActivo(entity.getActivo());
        domain.setUsuarioActualizacion(entity.getUsuarioActualizacion());
        domain.setFechaActualizacion(entity.getFechaActualizacion());
        return domain;
    }

    public WfClasificacionRedesEntity toEntity(WfClasificacionRedes domain) {
        if (domain == null) return null;
        WfClasificacionRedesEntity entity = new WfClasificacionRedesEntity();
        entity.setCodigo(domain.getCodigo());
        entity.setNombre(domain.getNombre());
        entity.setComentario(domain.getComentario());
        entity.setActivo(domain.getActivo());
        entity.setUsuarioActualizacion(domain.getUsuarioActualizacion());
        // fechaActualizacion no se mapea — la setea @PrePersist en la entidad
        return entity;
    }

    // ── ProveedorSalud ─────────────────────────────────────────────────────

    public WfProveedorSalud toDomain(WfProveedoresSaludEntity entity) {
        if (entity == null) return null;
        WfProveedorSalud domain = new WfProveedorSalud();
        domain.setCodigo(entity.getCodigo());
        domain.setNombre(entity.getNombre());
        domain.setDireccion(entity.getDireccion());
        domain.setTelefono(entity.getTelefono());
        domain.setComentario(entity.getComentario());
        domain.setActivo(entity.getActivo());
        domain.setUsuarioActualizacion(entity.getUsuarioActualizacion());
        domain.setFechaActualizacion(entity.getFechaActualizacion());
        return domain;
    }

    public WfProveedoresSaludEntity toEntity(WfProveedorSalud domain) {
        if (domain == null) return null;
        WfProveedoresSaludEntity entity = new WfProveedoresSaludEntity();
        entity.setCodigo(domain.getCodigo());
        entity.setNombre(domain.getNombre());
        entity.setDireccion(domain.getDireccion());
        entity.setTelefono(domain.getTelefono());
        entity.setComentario(domain.getComentario());
        entity.setActivo(domain.getActivo());
        entity.setUsuarioActualizacion(domain.getUsuarioActualizacion());
        return entity;
    }

    // ── RedHospitalaria ────────────────────────────────────────────────────

    public WfRedHospitalaria toDomain(WfRedesHospitalariasEntity entity) {
        if (entity == null) return null;
        WfRedHospitalaria domain = new WfRedHospitalaria();
        domain.setCodigo(entity.getCodigo());
        domain.setCodigoProveedor(entity.getCodigoProveedor());
        domain.setCodigoClasificacion(entity.getCodigoClasificacion());
        domain.setCodigoTipo(entity.getCodigoTipo());
        domain.setCodigoProvincia(entity.getCodigoProvincia());
        domain.setCiudad(entity.getCiudad());
        domain.setNombre(entity.getNombre());
        domain.setDireccion(entity.getDireccion());
        domain.setTelefono(entity.getTelefono());
        domain.setActivo(entity.getActivo());
        domain.setUsuarioActualizacion(entity.getUsuarioActualizacion());
        domain.setFechaActualizacion(entity.getFechaActualizacion());
        return domain;
    }

    public WfRedesHospitalariasEntity toEntity(WfRedHospitalaria domain) {
        if (domain == null) return null;
        WfRedesHospitalariasEntity entity = new WfRedesHospitalariasEntity();
        entity.setCodigo(domain.getCodigo());
        entity.setCodigoProveedor(domain.getCodigoProveedor());
        entity.setCodigoClasificacion(domain.getCodigoClasificacion());
        entity.setCodigoTipo(domain.getCodigoTipo());
        entity.setCodigoProvincia(domain.getCodigoProvincia());
        entity.setCiudad(domain.getCiudad());
        entity.setNombre(domain.getNombre());
        entity.setDireccion(domain.getDireccion());
        entity.setTelefono(domain.getTelefono());
        entity.setActivo(domain.getActivo());
        entity.setUsuarioActualizacion(domain.getUsuarioActualizacion());
        return entity;
    }

    // ── TipoCentroSalud ────────────────────────────────────────────────────

    public WfTipoCentroSalud toDomain(WfTipoCentrosSaludEntity entity) {
        if (entity == null) return null;
        WfTipoCentroSalud domain = new WfTipoCentroSalud();
        domain.setCodigo(entity.getCodigo());
        domain.setNombre(entity.getNombre());
        domain.setComentario(entity.getComentario());
        domain.setActivo(entity.getActivo());
        domain.setUsuarioActualizacion(entity.getUsuarioActualizacion());
        domain.setFechaActualizacion(entity.getFechaActualizacion());
        return domain;
    }

    public WfTipoCentrosSaludEntity toEntity(WfTipoCentroSalud domain) {
        if (domain == null) return null;
        WfTipoCentrosSaludEntity entity = new WfTipoCentrosSaludEntity();
        entity.setCodigo(domain.getCodigo());
        entity.setNombre(domain.getNombre());
        entity.setComentario(domain.getComentario());
        entity.setActivo(domain.getActivo());
        entity.setUsuarioActualizacion(domain.getUsuarioActualizacion());
        return entity;
    }

    // ── Projection → DTO (compartido por los 4 adapters) ──────────────────

    public CatalogoRedesDto toCatalogoDto(CatalogoRedesResponse projection) {
        if (projection == null) return null;
        CatalogoRedesDto dto = new CatalogoRedesDto();
        dto.setCodigo(projection.getCodigo());
        dto.setNombre(projection.getNombre());
        return dto;
    }

    public List<CatalogoRedesDto> toCatalogoDtoList(List<CatalogoRedesResponse> projections) {
        if (projections == null) return List.of();
        return projections.stream().map(this::toCatalogoDto).collect(Collectors.toList());
    }

    public RedesHospitalariasDto toRedesDto(RedesHospitalariasFiltroResponse projection) {
        if (projection == null) return null;
        RedesHospitalariasDto dto = new RedesHospitalariasDto();
        dto.setCodigo(projection.getCodigo());
        dto.setNombre(projection.getNombre());
        dto.setActivo(projection.getActivo());
        dto.setComentario(projection.getComentario());
        dto.setUsuarioActualizacion(projection.getUsuarioActualizacion());
        dto.setFechaActualizacion(projection.getFechaActualizacion());
        return dto;
    }

    public List<RedesHospitalariasDto> toRedesDtoList(List<RedesHospitalariasFiltroResponse> projections) {
        if (projections == null) return List.of();
        return projections.stream().map(this::toRedesDto).collect(Collectors.toList());
    }

    public Page<RedesHospitalariasDto> toRedesDtoPage(Page<RedesHospitalariasFiltroResponse> page) {
        return page.map(this::toRedesDto);
    }
}
