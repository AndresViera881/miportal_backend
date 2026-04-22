package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCuotas;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfCuotasRepositoryPort {
    Page<WfCuotas> buscarPorProceso(Long codigoProceso, Pageable pageable);
    List<WfCuotas> buscarPorCodigoProceso(Long codigoProceso);
    WfCuotas           guardar(WfCuotas cuotas);
    Optional<WfCuotas> buscarPorCodigo(Long codigo, Long codigoProceso);
    void               eliminar(Long codigo, Long codigoProceso);
}
