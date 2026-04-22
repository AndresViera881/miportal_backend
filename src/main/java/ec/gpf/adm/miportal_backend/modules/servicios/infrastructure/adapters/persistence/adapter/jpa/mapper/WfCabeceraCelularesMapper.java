package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCabeceraCelulares;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCabeceraCelularesEntity;
import org.springframework.stereotype.Component;

@Component
public class WfCabeceraCelularesMapper {

    public WfCabeceraCelulares toDomain(WfCabeceraCelularesEntity e) {
        if (e == null) return null;
        WfCabeceraCelulares d = new WfCabeceraCelulares();
        d.setCodigo(e.getCodigo());
        d.setFechaIngreso(e.getFechaIngreso());
        d.setMes(e.getMes());
        d.setAnio(e.getAnio());
        d.setNombreUsuario(e.getNombreUsuario());
        d.setCodigoProveedor(e.getCodigoProveedor());
        d.setNoDisponible(e.getNoDisponible());
        // NOTA: la relación @ManyToOne wfProveedoresGPF se ignora intencionalmente —
        // el dominio solo necesita el código foráneo, no el objeto completo
        return d;
    }

    public WfCabeceraCelularesEntity toEntity(WfCabeceraCelulares d) {
        if (d == null) return null;
        WfCabeceraCelularesEntity e = new WfCabeceraCelularesEntity();
        e.setCodigo(d.getCodigo());
        e.setFechaIngreso(d.getFechaIngreso());
        e.setMes(d.getMes());
        e.setAnio(d.getAnio());
        e.setNombreUsuario(d.getNombreUsuario());
        e.setCodigoProveedor(d.getCodigoProveedor());
        e.setNoDisponible(d.getNoDisponible());
        return e;
    }

}
