package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfEstadosSolicitud;

import java.util.List;

public interface WfEstadosSolicitudRepositoryPort {
    List<WfEstadosSolicitud> listarTodo();
}
