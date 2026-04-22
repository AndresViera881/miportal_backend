package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ResponseProveedoresGPFDto;

import java.util.List;

public interface WfProveedoresGPFServicePortUseCase {
    List<ResponseProveedoresGPFDto> listarTodo();
}
