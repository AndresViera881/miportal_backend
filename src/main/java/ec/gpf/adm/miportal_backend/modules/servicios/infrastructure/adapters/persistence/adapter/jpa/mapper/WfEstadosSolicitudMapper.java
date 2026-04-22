package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfEstadosSolicitud;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfEstadosSolicitudEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfEstadosSolicitudMapper {

    public WfEstadosSolicitud toDomain(WfEstadosSolicitudEntity e) {
        if (e == null) return null;
        WfEstadosSolicitud d = new WfEstadosSolicitud();
        d.setCodigo(e.getCodigo());
        d.setDescripcion(e.getDescripcion());
        return d;
    }

    public WfEstadosSolicitudEntity toEntity(WfEstadosSolicitud d) {
        if (d == null) return null;
        WfEstadosSolicitudEntity e = new WfEstadosSolicitudEntity();
        e.setCodigo(d.getCodigo());
        e.setDescripcion(d.getDescripcion());
        return e;
    }

    public List<WfEstadosSolicitud> toDomainList(List<WfEstadosSolicitudEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
