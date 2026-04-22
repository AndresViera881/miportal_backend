package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallas;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTallasEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfTallasMapper {
    public WfTallas toDomain(WfTallasEntity e) {
        if (e == null) return null;
        WfTallas d = new WfTallas();
        d.setCodigo(e.getCodigo());
        d.setDescripcion(e.getDescripcion());
        d.setActivo(e.getActivo());
        return d;
    }

    public WfTallasEntity toEntity(WfTallas d) {
        if (d == null) return null;
        WfTallasEntity e = new WfTallasEntity();
        e.setCodigo(d.getCodigo());
        e.setDescripcion(d.getDescripcion());
        e.setActivo(d.getActivo());
        return e;
    }

    // buscarFiltrosBusqueda() devuelve CatalogoResponse (projection con codigo+descripcion+activo)
    public CatalogoDto toCatalogoDto(CatalogoResponse r) {
        if (r == null) return null;
        CatalogoDto dto = new CatalogoDto();
        dto.setCodigo(r.getCodigo());
        dto.setDescripcion(r.getDescripcion());
        return dto;
    }

    public List<WfTallas> toDomainList(List<WfTallasEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }

    public List<CatalogoDto> toCatalogoDtoList(List<CatalogoResponse> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toCatalogoDto).collect(Collectors.toList());
    }
}
