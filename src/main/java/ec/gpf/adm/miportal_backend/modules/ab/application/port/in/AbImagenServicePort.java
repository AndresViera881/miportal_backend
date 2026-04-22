package ec.gpf.adm.miportal_backend.modules.ab.application.port.in;

import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagen;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagenId;

/**
 * INPUT PORT — casos de uso expuestos para Imagen.
 * Llamado por WfUsuariosController y AutenticacionController (seguridad).
 * Implementado por ImagenService (application).
 */

public interface AbImagenServicePort {
    AbImagen findOneByUsername(String usuario);
    AbImagen findById(AbImagenId id);
    AbImagen guardar(AbImagen imagen);
}
