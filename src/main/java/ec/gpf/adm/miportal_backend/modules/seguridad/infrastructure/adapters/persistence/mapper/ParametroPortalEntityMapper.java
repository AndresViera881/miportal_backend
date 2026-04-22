package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.ParametroCatalogoDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.ParametroPortal;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfParametrosNuestroPortalEntity;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class ParametroPortalEntityMapper {

    public ParametroPortal toDomain(WfParametrosNuestroPortalEntity entity) {
        if (entity == null) return null;
        ParametroPortal domain = new ParametroPortal();
        domain.setCodigo(entity.getCodigo());
        domain.setCodigoProceso(entity.getCodigoProceso());
        domain.setNombre(entity.getNombre());
        domain.setDescripcion(entity.getDescripcion());
        domain.setValor(entity.getValor());
        domain.setTipo(entity.getTipo());
        domain.setTexto(entity.getTexto());
        return domain;
    }

    public WfParametrosNuestroPortalEntity toEntity(ParametroPortal domain) {
        if (domain == null) return null;
        WfParametrosNuestroPortalEntity entity = new WfParametrosNuestroPortalEntity();
        entity.setCodigo(domain.getCodigo());
        entity.setCodigoProceso(domain.getCodigoProceso());
        entity.setNombre(domain.getNombre());
        entity.setDescripcion(domain.getDescripcion());
        entity.setValor(domain.getValor());
        entity.setTipo(domain.getTipo());
        entity.setTexto(domain.getTexto());
        return entity;
    }

    public ParametroCatalogoDto toCatalogoDto(CatalogoResponse projection) {
        if (projection == null) return null;
        ParametroCatalogoDto dto = new ParametroCatalogoDto();
        dto.setCodigo(projection.getCodigo());
        dto.setCodigoProceso(projection.getCodigoProceso());
        dto.setNombreParametro(projection.getNombreParametro());
        dto.setDescripcion(projection.getDescripcion());
        dto.setValor(projection.getValor());
        dto.setTipo(projection.getTipo());
        dto.setTexto(projection.getTexto());
        return dto;
    }

    // Preserva la metadata de paginación (totalElements, totalPages, etc.)
    public Page<ParametroCatalogoDto> toCatalogoDtoPage(Page<CatalogoResponse> page) {
        return page.map(this::toCatalogoDto);
    }
}
