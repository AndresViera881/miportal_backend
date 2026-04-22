package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfProcesos;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfProcesosEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfProcesosMapper {

    public WfProcesos toDomain(WfProcesosEntity e) {
        if (e == null) return null;
        WfProcesos d = new WfProcesos();
        d.setCodigo(e.getCodigo());
        d.setDescripcion(e.getDescripcion());
        d.setPagoCuotas(e.getPagoCuotas());
        d.setNombreInternoProceso(e.getNombreInternoProceso());
        d.setNombreServicio(e.getNombreServicio());
        d.setParametros(e.getParametros());
        return d;
    }

    public WfProcesosEntity toEntity(WfProcesos d) {
        if (d == null) return null;
        WfProcesosEntity e = new WfProcesosEntity();
        e.setCodigo(d.getCodigo());
        e.setDescripcion(d.getDescripcion());
        e.setPagoCuotas(d.getPagoCuotas());
        e.setNombreInternoProceso(d.getNombreInternoProceso());
        e.setNombreServicio(d.getNombreServicio());
        e.setParametros(d.getParametros());
        return e;
    }

    public List<WfProcesos> toDomainList(List<WfProcesosEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
