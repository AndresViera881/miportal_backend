package ec.gpf.adm.miportal_backend.modules.administracion.application.port.out;

import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdProvincia;

import java.util.List;

public interface AdProvinciasRepositoryPort {
    List<AdProvincia> listarProvincias();
}
