package ec.gpf.adm.miportal_backend.modules.administracion.application.port.in;

import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdProvincia;

import java.util.List;

public interface ListarAdProvinciasUseCase {
    List<AdProvincia> ejecutar();
}
