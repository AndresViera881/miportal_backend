package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablaPrestamos;

import java.util.List;

public interface WfTablaPrestamosServicePortUseCase {
    List<WfTablaPrestamos> buscarTodo();
}
