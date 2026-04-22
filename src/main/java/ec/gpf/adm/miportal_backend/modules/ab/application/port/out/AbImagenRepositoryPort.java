package ec.gpf.adm.miportal_backend.modules.ab.application.port.out;

import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagen;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagenId;

import java.util.Optional;

/**
 * OUTPUT PORT — lo que la aplicación necesita de persistencia para Imagen.
 * Implementado por ImagenJpaAdapter (infrastructure).
 */

public interface AbImagenRepositoryPort {
    AbImagen findOneByUsername(String usuario);
    AbImagen findById(AbImagenId id);
    AbImagen save(AbImagen imagen);
}
