package ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out;

import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.Aplicacion;

import java.util.List;

/**
 * OUTPUT PORT — persistencia para Aplicacion.
 */

public interface AplicacionRepositoryPort {
    Aplicacion findById(String codigo);
    List<Aplicacion> getAll();
}
