package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfProcesos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfProcesosRepositoryPort {
    Optional<WfProcesos> obtenerProcesosPorCodigo(Long codigoProceso);
    List<WfProcesos> listarProcesosValidos();
    Page<WfProcesos> listarTodas(Pageable pageable);
}
