package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfEstadosCelular;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfEstadosCelularRepositoryPort {
    List<WfEstadosCelular> listarTodo();
    List<CatalogoDto>         listarCatalogoEstadosCelular();
    Page<WfEstadosCelular> listarTodas(Pageable pageable);
    WfEstadosCelular          guardar(WfEstadosCelular estadosCelular);
    Optional<WfEstadosCelular> buscarPorCodigo(Long codigo);
    void                      eliminar(Long codigo);
}
