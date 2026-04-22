package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablaPrestamos;

import java.util.List;

public interface WfTablaPrestamosRepositoryPort {
    List<WfTablaPrestamos> buscarTodo();
}
