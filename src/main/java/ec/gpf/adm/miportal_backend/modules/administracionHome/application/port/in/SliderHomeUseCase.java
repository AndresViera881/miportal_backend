package ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.in;

import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.rest.dto.response.SliderHomeResponseDto;

import java.util.List;

/**
 * Puerto de entrada para el Slider del Home.
 * El controller solo depende de esta interfaz.
 */
public interface SliderHomeUseCase {
    /** Lista todos los sliders con activo='S', incluye imagen en base64. */
    List<SliderHomeResponseDto> listarSliderActivos();
}
