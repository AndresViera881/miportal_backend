package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCuotas;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WfCuotasServicePortUseCase {
    Page<WfCuotas> buscarPorProceso(Long codigoProceso, Pageable pageable);
    List<WfCuotas> buscarPorCodigoProceso(Long codigoProceso);
    WfCuotas        guardar(WfCuotas cuotas);
    WfCuotas        buscarPorCodigo(Long codigo, Long codigoProceso);
    void            eliminar(Long codigo, Long codigoProceso);
}
