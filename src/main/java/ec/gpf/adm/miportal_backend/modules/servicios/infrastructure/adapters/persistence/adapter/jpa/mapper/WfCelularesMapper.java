package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelulares;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCelularesEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfCelularesMapper {

    public WfCelulares toDomain(WfCelularesEntity e) {
        if (e == null) return null;
        WfCelulares d = new WfCelulares();
        d.setCodigo(e.getCodigo());
        d.setDescripcion(e.getDescripcion());
        d.setActivo(e.getActivo());
        d.setImagen(e.getImagen()); // @Lob — byte[] se pasa directo
        return d;
    }

    public WfCelularesEntity toEntity(WfCelulares d) {
        if (d == null) return null;
        WfCelularesEntity e = new WfCelularesEntity();
        e.setCodigo(d.getCodigo());
        e.setDescripcion(d.getDescripcion());
        e.setActivo(d.getActivo());
        e.setImagen(d.getImagen());
        return e;
    }

    // Las queries nativas de Celulares usan CatalogoResponse para paginados/catálogo
    // (codigo + descripcion — imagen no viaja en los listados)
    public CatalogoDto toCatalogoDto(CatalogoResponse r) {
        if (r == null) return null;
        CatalogoDto dto = new CatalogoDto();
        dto.setCodigo(r.getCodigo());
        dto.setDescripcion(r.getDescripcion());
        return dto;
    }

    public List<WfCelulares> toDomainList(List<WfCelularesEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }

    public List<CatalogoDto> toCatalogoDtoList(List<CatalogoResponse> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toCatalogoDto).collect(Collectors.toList());
    }
}
