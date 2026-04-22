package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablasAmortizacion;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTablasAmortizacionEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTablasAmortizacionPk;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfTablasAmortizacionMapper {

    public WfTablasAmortizacion toDomain(WfTablasAmortizacionEntity e) {
        if (e == null) return null;
        WfTablasAmortizacion d = new WfTablasAmortizacion();
        if (e.getId() != null) {
            ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablasAmortizacionPK pk =
                    new ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablasAmortizacionPK();
            pk.setCodigoSolicitudColaborador(e.getId().getCodigoSolicitudColaborador());
            pk.setNumeroCuota(e.getId().getNumeroCuota());
            d.setId(pk);
        }
        d.setAlicuota(e.getAlicuota());
        d.setAmortizacion(e.getAmortizacion());
        d.setCapital(e.getCapital());
        d.setFechaCuota(e.getFechaCuota());
        d.setInteres(e.getInteres());
        d.setPorcentajeMensual(e.getPorcentajeMensual());
        d.setValorActual(e.getValorActual());
        return d;
    }

    public WfTablasAmortizacionEntity toEntity(WfTablasAmortizacion d) {
        if (d == null) return null;
        WfTablasAmortizacionEntity e = new WfTablasAmortizacionEntity();
        if (d.getId() != null) {
            WfTablasAmortizacionPk pk = new WfTablasAmortizacionPk();
            pk.setCodigoSolicitudColaborador(d.getId().getCodigoSolicitudColaborador());
            pk.setNumeroCuota(d.getId().getNumeroCuota());
            e.setId(pk);
        }
        e.setAlicuota(d.getAlicuota());
        e.setAmortizacion(d.getAmortizacion());
        e.setCapital(d.getCapital());
        e.setFechaCuota(d.getFechaCuota());
        e.setInteres(d.getInteres());
        e.setPorcentajeMensual(d.getPorcentajeMensual());
        e.setValorActual(d.getValorActual());
        return e;
    }

    public List<WfTablasAmortizacion> toDomainList(List<WfTablasAmortizacionEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
