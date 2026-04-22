package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLineasCelulares;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WfLineasCelularesServicePortUseCase {
    List<WfLineasCelulares> listarCatalogo();
    Page<WfLineasCelulares> listarTodo(Pageable pageable);
    WfLineasCelulares        guardar(WfLineasCelulares lineas);
    WfLineasCelulares        buscarPorCodigo(Long codigo);
    void                     eliminar(Long codigo);
}
