package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.rest.dto.mapper;

import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.SliderHome;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity.WfSliderHomeEntity;
import org.springframework.stereotype.Component;

/**
 * Traduce entre WfSliderHomeEntity (JPA) y SliderHome (dominio).
 * Único lugar donde se convierte "S"/"N" ↔ boolean para Slider.
 */
@Component
public class SliderHomeEntityMapper {

    public SliderHome toDomain(WfSliderHomeEntity e) {
        if (e == null) return null;
        return new SliderHome(
                e.getCodigo(),
                e.getDescripcion(),
                "S".equalsIgnoreCase(e.getActivo()),
                e.getImagen(),
                e.getUsuarioActualizacion(),
                e.getFechaActualizacion()
        );
    }
}
