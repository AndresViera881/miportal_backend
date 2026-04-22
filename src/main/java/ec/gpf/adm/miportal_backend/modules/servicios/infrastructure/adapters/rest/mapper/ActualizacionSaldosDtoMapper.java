package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfActualizacionSaldos;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfActualizacionSaldosPK;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.ActualizacionSaldosRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ActualizacionSaldosDtoMapper {
    public WfActualizacionSaldos toDomain(ActualizacionSaldosRequest r) {
        WfActualizacionSaldos d = new WfActualizacionSaldos();
        WfActualizacionSaldosPK pk = new WfActualizacionSaldosPK();
        pk.setCodigo(r.getCodigo());
        pk.setLinea(r.getLinea());
        d.setId(pk);
        d.setAhorroSinInteres(r.getAhorroSinInteres());
        d.setAhorroConInteres(r.getAhorroConInteres());
        d.setCuotaAhorroMensual(r.getCuotaAhorroMensual());
        d.setIdentificacion(r.getIdentificacion());
        d.setInteres(r.getInteres());
        d.setSaldoPrestamo(r.getSaldoPrestamo());
        d.setFecha(r.getFecha());
        d.setNombreUsuario(r.getNombreUsuario());
        d.setCodigoPersona(r.getCodigoPersona());
        return d;
    }

    public List<WfActualizacionSaldos> toDomainList(List<ActualizacionSaldosRequest> list) {
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
