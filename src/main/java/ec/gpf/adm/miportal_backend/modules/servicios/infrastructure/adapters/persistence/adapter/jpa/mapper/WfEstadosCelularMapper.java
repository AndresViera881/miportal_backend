package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfEstadosCelular;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfEstadosCelularEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfEstadosCelularMapper {

    public WfEstadosCelular toDomain(WfEstadosCelularEntity e) {
        if (e == null) return null;
        WfEstadosCelular d = new WfEstadosCelular();
        d.setCodigo(e.getCodigo());
        d.setDescripcion(e.getDescripcion());
        d.setEstado(e.getEstado());
        return d;
    }

    public WfEstadosCelularEntity toEntity(WfEstadosCelular d) {
        if (d == null) return null;
        WfEstadosCelularEntity e = new WfEstadosCelularEntity();
        e.setCodigo(d.getCodigo());
        e.setDescripcion(d.getDescripcion());
        e.setEstado(d.getEstado());
        return e;
    }

    // listarCatalogoEstadosCelular() retorna CatalogoResponse (projection)
    public CatalogoDto toCatalogoDto(CatalogoResponse r) {
        if (r == null) return null;
        CatalogoDto dto = new CatalogoDto();
        dto.setCodigo(r.getCodigo());
        dto.setDescripcion(r.getDescripcion());
        return dto;
    }

    public List<WfEstadosCelular> toDomainList(List<WfEstadosCelularEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }

    public List<CatalogoDto> toCatalogoDtoList(List<CatalogoResponse> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toCatalogoDto).collect(Collectors.toList());
    }
}
