package ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in;

import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.OpcionMenu;

import java.util.List;

/**
 * INPUT PORT — casos de uso para OpcionMenu.
 * El original tenía los métodos comentados; se deja listo
 * para cuando se active la feature de menú por usuario.
 */

public interface OpcionMenuPortUseCase {
    List<OpcionMenu> findMenuByUserName(String userName, String aplicacion);
}
