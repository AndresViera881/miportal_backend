package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity.mapper;

import ec.gpf.adm.miportal_backend.modules.administracion.application.dto.response.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.AdminHomeResponse;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.CatalogoResponseDto;
import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.DivisionHome;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity.WfDivisionHomeEntity;
import org.springframework.stereotype.Component;

@Component
public class DivisionHomeEntityMapper {
    /** WfDivisionHomeEntity → Domain (usado en findById y save) */
    public DivisionHome toDomain(WfDivisionHomeEntity e) {
        DivisionHome domain = new DivisionHome();
        domain.setCodigo(e.getCodigo());
        domain.setNombre(e.getNombre());
        domain.setComentario(e.getComentario());
        domain.setActivo("S".equalsIgnoreCase(e.getActivo()));
        domain.setUsuarioActualizacion(e.getUsuarioActualizacion());
        domain.setFechaActualizacion(e.getFechaActualizacion());
        return domain;
    }

    /** DivisionHomeResponse (proyección paginada) → Domain */
    public DivisionHome projectionToDomain(AdminHomeResponse p) {
        DivisionHome domain = new DivisionHome();
        domain.setCodigo(p.getCodigo());
        domain.setNombre(p.getNombre());
        domain.setComentario(p.getComentario());
        domain.setActivo("S".equalsIgnoreCase(p.getActivo()));
        domain.setUsuarioActualizacion(p.getUsuarioActualizacion());
        domain.setFechaActualizacion(p.getFechaActualizacion());
        return domain;
    }

    /** CatalogoResponse (proyección ligera) → CatalogoResponseDto */
    public CatalogoResponseDto catalogoToDto(CatalogoResponse c) {
        return new CatalogoResponseDto(c.getCodigo(), c.getNombre());
    }

    /** Domain → WfDivisionHomeEntity (usado en save) */
    public WfDivisionHomeEntity toEntity(DivisionHome d) {
        WfDivisionHomeEntity e = new WfDivisionHomeEntity();
        e.setCodigo(d.getCodigo());
        e.setNombre(d.getNombre());
        e.setComentario(d.getComentario());
        e.setActivo(d.isActivo() ? "S" : "N");
        e.setUsuarioActualizacion(d.getUsuarioActualizacion());
        e.setFechaActualizacion(d.getFechaActualizacion());
        return e;
    }
}
