package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRangosPermitidosRifa;

import java.util.List;

public interface WfRangosPermitidosRifaServicePortUseCase {
    List<WfRangosPermitidosRifa> listarCatalogoRangos();
}
