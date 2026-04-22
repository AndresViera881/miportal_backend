package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTipoItems;

import java.util.List;

public interface WfTipoItemsServicePortUseCase {
    List<WfTipoItems> listarTodo();
}
