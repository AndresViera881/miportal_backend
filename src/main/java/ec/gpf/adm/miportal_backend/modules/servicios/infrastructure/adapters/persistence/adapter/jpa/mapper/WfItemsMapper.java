package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ItemsDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.ItemsResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfItems;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfItemsEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfItemsMapper {

    // Entity → Domain
    // Datos propios de WF_ITEMS sin JOIN. base64 es @Transient — se pasa igual.
    public WfItems toDomain(WfItemsEntity e) {
        if (e == null) return null;
        WfItems d = new WfItems();
        d.setCodigo(e.getCodigo());
        d.setDescripcion(e.getDescripcion());
        d.setGenero(e.getGenero());
        d.setCodigoProceso(e.getCodigoProceso());
        d.setCodigoProveedor(e.getCodigoProveedor());
        d.setPrecio(e.getPrecio());
        d.setNoDisponible(e.getNoDisponible());
        d.setTipo(e.getTipo());
        d.setActivo(e.getActivo());
        d.setImagen(e.getImagen());
        d.setBase64(e.getBase64());
        // La relación @ManyToOne wfProveedoresGPF se ignora — no pertenece al dominio
        return d;
    }

    // Domain → Entity
    public WfItemsEntity toEntity(WfItems d) {
        if (d == null) return null;
        WfItemsEntity e = new WfItemsEntity();
        e.setCodigo(d.getCodigo());
        e.setDescripcion(d.getDescripcion());
        e.setGenero(d.getGenero());
        e.setCodigoProceso(d.getCodigoProceso());
        e.setCodigoProveedor(d.getCodigoProveedor());
        e.setPrecio(d.getPrecio());
        e.setNoDisponible(d.getNoDisponible());
        e.setTipo(d.getTipo());
        e.setActivo(d.getActivo());
        e.setImagen(d.getImagen());
        e.setBase64(d.getBase64());
        return e;
    }

    // ItemsResponse (projection con JOIN) → ItemsDto
    // Usado por todos los métodos paginados que enriquecen con datos del proveedor
    public ItemsDto toDto(ItemsResponse r) {
        if (r == null) return null;
        ItemsDto dto = new ItemsDto();
        dto.setCodigo(r.getCodigo());
        dto.setDescripcion(r.getDescripcion());
        dto.setGenero(r.getGenero());
        dto.setCodigoProceso(r.getCodigoProceso());
        dto.setCodigoProveedor(r.getCodigoProveedor());
        dto.setNombresProveedor(r.getNombresProveedor()); // del JOIN con ab_personas
        dto.setRazonSocial(r.getRazonSocial());           // del JOIN con ab_personas
        dto.setPrecio(r.getPrecio());
        dto.setNoDisponible(r.getNoDisponible());
        dto.setTipo(r.getTipo() != null ? r.getTipo().toString() : null);
        dto.setActivo(r.getActivo());
        return dto;
    }

    // ── CatalogoResponse → CatalogoDto ───────────────────────────────────────
    // Para los métodos de catálogo simples (listarCatalogoItemsPorProceso, etc.)
    public CatalogoDto toCatalogoDto(CatalogoResponse r) {
        if (r == null) return null;
        CatalogoDto dto = new CatalogoDto();
        dto.setCodigo(r.getCodigo());
        dto.setDescripcion(r.getDescripcion());
        dto.setCodigoProceso(r.getCodigoProceso());
        dto.setCodigoProveedor(r.getCodigoProveedor());
        dto.setPrecio(r.getPrecio());
        dto.setGenero(r.getGenero());
        dto.setNoDisponible(r.getNoDisponible());
        dto.setActivo(r.getActivo());
        dto.setRazonSocial(r.getRazonSocial());
        return dto;
    }

    public List<WfItems> toDomainList(List<WfItemsEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }

    public List<ItemsDto> toDtoList(List<ItemsResponse> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<CatalogoDto> toCatalogoDtoList(List<CatalogoResponse> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toCatalogoDto).collect(Collectors.toList());
    }
}
