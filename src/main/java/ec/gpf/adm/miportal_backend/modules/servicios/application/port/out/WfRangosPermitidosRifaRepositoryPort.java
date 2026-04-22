package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRangosPermitidosRifa;

import java.util.List;

public interface WfRangosPermitidosRifaRepositoryPort {
    List<WfRangosPermitidosRifa> listarCatalogoRangos();
}
