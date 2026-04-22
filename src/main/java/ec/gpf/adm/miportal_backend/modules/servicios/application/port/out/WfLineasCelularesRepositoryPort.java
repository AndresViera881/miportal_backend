package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLineasCelulares;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfLineasCelularesRepositoryPort {
    List<WfLineasCelulares> listarCatalogo();
    Page<WfLineasCelulares> listarTodo(Pageable pageable);
    WfLineasCelulares          guardar(WfLineasCelulares lineasCelulares);
    Optional<WfLineasCelulares> buscarPorCodigo(Long codigo);
    void                       eliminar(Long codigo);
}
