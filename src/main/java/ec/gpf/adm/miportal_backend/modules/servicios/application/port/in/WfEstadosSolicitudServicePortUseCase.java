package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfEstadosSolicitud;

import java.util.List;

public interface WfEstadosSolicitudServicePortUseCase {
    List<WfEstadosSolicitud> listarTodo();
}
