package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillaExtraordinaria;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfPlantillaExtraordinariaEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfPlantillaExtraordinariaPK;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfPlantillaExtraordinariaMapper {

    public WfPlantillaExtraordinaria toDomain(WfPlantillaExtraordinariaEntity e) {
        if (e == null) return null;
        WfPlantillaExtraordinaria d = new WfPlantillaExtraordinaria();

        // Mapear la PK compuesta entity → domain
        if (e.getId() != null) {
            ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillaExtraordinariaPK pk =
                    new ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillaExtraordinariaPK();
            pk.setCodigoPlantilla(e.getId().getCodigoPlantilla());
            pk.setCodigoPersona(e.getId().getCodigoPersona());
            d.setId(pk);
        }

        d.setFechaInicial(e.getFechaInicial());   // seteado por @PrePersist
        d.setCuota(e.getCuota());
        d.setMonto(e.getMonto());
        d.setPlazo(e.getPlazo());
        d.setInteres(e.getInteres());
        d.setCodigoMotivoPrestamo(e.getCodigoMotivoPrestamo());
        d.setIdentificacion(e.getIdentificacion()); // @Transient — campo auxiliar
        return d;
    }

    public WfPlantillaExtraordinariaEntity toEntity(WfPlantillaExtraordinaria d) {
        if (d == null) return null;
        WfPlantillaExtraordinariaEntity e = new WfPlantillaExtraordinariaEntity();

        // Mapear la PK compuesta domain → entity
        if (d.getId() != null) {
            WfPlantillaExtraordinariaPK pk = new WfPlantillaExtraordinariaPK();
            pk.setCodigoPlantilla(d.getId().getCodigoPlantilla());
            pk.setCodigoPersona(d.getId().getCodigoPersona());
            e.setId(pk);
        }

        // fechaInicial NO se mapea: @PrePersist la asigna al persistir
        e.setCuota(d.getCuota());
        e.setMonto(d.getMonto());
        e.setPlazo(d.getPlazo());
        e.setInteres(d.getInteres());
        e.setCodigoMotivoPrestamo(d.getCodigoMotivoPrestamo());
        e.setIdentificacion(d.getIdentificacion());
        return e;
    }

    public List<WfPlantillaExtraordinaria> toDomainList(List<WfPlantillaExtraordinariaEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
