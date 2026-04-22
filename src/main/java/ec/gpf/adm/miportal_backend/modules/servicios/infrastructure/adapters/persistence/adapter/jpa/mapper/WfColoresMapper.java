package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfColores;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfColoresEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfColoresMapper {

    public WfColores toDomain(WfColoresEntity e) {
        if (e == null) return null;
        WfColores d = new WfColores();
        d.setCodigo(e.getCodigo());
        d.setDescripcion(e.getDescripcion());
        d.setActivo(e.getActivo());
        return d;
    }

    public WfColoresEntity toEntity(WfColores d) {
        if (d == null) return null;
        WfColoresEntity e = new WfColoresEntity();
        e.setCodigo(d.getCodigo());
        e.setDescripcion(d.getDescripcion());
        e.setActivo(d.getActivo());
        return e;
    }

    // La query nativa buscarFiltrosBusqueda devuelve CatalogoResponse (projection)
    // — solo tiene codigo + descripcion + activo — lo mapeamos a CatalogoDto
    public CatalogoDto toCatalogoDto(CatalogoResponse r) {
        if (r == null) return null;
        CatalogoDto dto = new CatalogoDto();
        dto.setCodigo(r.getCodigo());
        dto.setDescripcion(r.getDescripcion());
        return dto;
    }

    public List<WfColores> toDomainList(List<WfColoresEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }

    public List<CatalogoDto> toCatalogoDtoList(List<CatalogoResponse> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toCatalogoDto).collect(Collectors.toList());
    }
}
