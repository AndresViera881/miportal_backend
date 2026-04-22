package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfEstadosCelular;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WfEstadosCelularServicePortUseCase {
    List<WfEstadosCelular> listarTodo();
    List<CatalogoDto>       listarCatalogoEstadosCelular();
    Page<WfEstadosCelular> listarTodas(Pageable pageable);
    WfEstadosCelular        guardar(WfEstadosCelular estadosCelular);
    WfEstadosCelular        buscarPorCodigo(Long codigo);
    void                    eliminar(Long codigo);
}
