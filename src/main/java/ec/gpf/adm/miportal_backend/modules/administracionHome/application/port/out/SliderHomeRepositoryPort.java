package ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.out;

import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.SliderHome;

import java.util.List;

/**
 * Puerto de salida para persistencia de SliderHome.
 * No conoce JPA — solo define qué necesita el caso de uso.
 */
public interface SliderHomeRepositoryPort {
    List<SliderHome> buscarImagenesActivasSlider();
}
