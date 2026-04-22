package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfActualizacionSaldos;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfActualizacionSaldosPK;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfActualizacionSaldosEntity;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfActualizacionSaldosPKEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfActualizacionSaldosMapper {
    public WfActualizacionSaldos toDomain(WfActualizacionSaldosEntity e) {
        if (e == null) return null;
        WfActualizacionSaldos d = new WfActualizacionSaldos();
        if (e.getId() != null) {
            WfActualizacionSaldosPK pk = new WfActualizacionSaldosPK();
            pk.setCodigo(e.getId().getCodigo());
            pk.setLinea(e.getId().getLinea());
            d.setId(pk);
        }
        d.setAhorroSinInteres(e.getAhorroSinInteres());
        d.setAhorroConInteres(e.getAhorroConInteres());
        d.setCuotaAhorroMensual(e.getCuotaAhorroMensual());
        d.setIdentificacion(e.getIdentificacion());
        d.setInteres(e.getInteres());
        d.setSaldoPrestamo(e.getSaldoPrestamo());
        d.setFecha(e.getFecha());
        d.setNombreUsuario(e.getNombreUsuario());
        d.setCodigoPersona(e.getCodigoPersona());
        return d;
    }

    public WfActualizacionSaldosEntity toEntity(WfActualizacionSaldos d) {
        if (d == null) return null;

        WfActualizacionSaldosEntity e = new WfActualizacionSaldosEntity();

        if (d.getId() != null) {
            WfActualizacionSaldosPKEntity pk = new WfActualizacionSaldosPKEntity();
            pk.setCodigo(d.getId().getCodigo());
            pk.setLinea(d.getId().getLinea());
            e.setId(pk);
        }

        e.setAhorroSinInteres(d.getAhorroSinInteres());
        e.setAhorroConInteres(d.getAhorroConInteres());
        e.setCuotaAhorroMensual(d.getCuotaAhorroMensual());
        e.setIdentificacion(d.getIdentificacion());
        e.setInteres(d.getInteres());
        e.setSaldoPrestamo(d.getSaldoPrestamo());
        e.setFecha(d.getFecha());
        e.setNombreUsuario(d.getNombreUsuario());
        e.setCodigoPersona(d.getCodigoPersona());

        return e;
    }

    public List<WfActualizacionSaldos> toDomainList(List<WfActualizacionSaldosEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
