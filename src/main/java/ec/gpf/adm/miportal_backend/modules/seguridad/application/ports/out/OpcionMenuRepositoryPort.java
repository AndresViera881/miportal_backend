package ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out;

import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.OpcionMenu;

import java.util.List;

/**
 * OUTPUT PORT — persistencia para OpcionMenu.
 */

public interface OpcionMenuRepositoryPort {
    List<OpcionMenu> findMenuByUserName(String userName, String aplicacion);
}
