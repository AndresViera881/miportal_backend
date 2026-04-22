package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ResponseProveedoresGPFDto;

import java.util.List;

public interface WfProveedoresGPFRepositoryPort {
    List<ResponseProveedoresGPFDto> listarTodo();
}
