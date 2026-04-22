package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRegistrosPlanDental;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfRegistrosPlanDentalEntity;
import org.springframework.stereotype.Component;

@Component
public class WfRegistrosPlanDentalMapper {

    public WfRegistrosPlanDental toDomain(WfRegistrosPlanDentalEntity e) {
        if (e == null) return null;
        WfRegistrosPlanDental d = new WfRegistrosPlanDental();
        d.setCodigoPersona(e.getCodigoPersona());
        d.setCodigoTipoPlan(e.getCodigoTipoPlan());
        d.setFechaInicio(e.getFechaInicio());
        d.setFechaFin(e.getFechaFin());
        d.setFechaActualizacion(e.getFechaActualizacion());
        d.setValorActual(e.getValorActual());
        d.setEstado(e.getEstado());
        return d;
    }

    public WfRegistrosPlanDentalEntity toEntity(WfRegistrosPlanDental d) {
        if (d == null) return null;
        WfRegistrosPlanDentalEntity e = new WfRegistrosPlanDentalEntity();
        e.setCodigoPersona(d.getCodigoPersona());
        e.setCodigoTipoPlan(d.getCodigoTipoPlan());
        e.setFechaInicio(d.getFechaInicio());
        e.setFechaFin(d.getFechaFin());
        e.setFechaActualizacion(d.getFechaActualizacion());
        e.setValorActual(d.getValorActual());
        e.setEstado(d.getEstado());
        return e;
    }
}
