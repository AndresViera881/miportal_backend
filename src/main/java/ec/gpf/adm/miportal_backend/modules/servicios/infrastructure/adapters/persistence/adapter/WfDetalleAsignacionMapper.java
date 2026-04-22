package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfDetalleAsignacion;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfDetalleAsignacionEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfDetalleAsignacionMapper {
    public WfDetalleAsignacion toDomain(WfDetalleAsignacionEntity e) {
        if (e == null) return null;
        WfDetalleAsignacion d = new WfDetalleAsignacion();
        d.setCodigo(e.getCodigo());
        d.setCodigoAsignacion(e.getCodigoAsignacion());
        d.setIdentificacion(e.getIdentificacion());
        return d;
    }

    public WfDetalleAsignacionEntity toEntity(WfDetalleAsignacion d) {
        if (d == null) return null;
        WfDetalleAsignacionEntity e = new WfDetalleAsignacionEntity();
        e.setCodigo(d.getCodigo());
        e.setCodigoAsignacion(d.getCodigoAsignacion());
        e.setIdentificacion(d.getIdentificacion());
        return e;
    }

    public List<WfDetalleAsignacion> toDomainList(List<WfDetalleAsignacionEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
