package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCuotasServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfCuotasRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCuotas;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfCuotasService implements WfCuotasServicePortUseCase {

    private final WfCuotasRepositoryPort repositoryPort;

    public WfCuotasService(WfCuotasRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override public Page<WfCuotas> buscarPorProceso(Long cp, Pageable p) {
        return repositoryPort.buscarPorProceso(cp, p);
    }
    @Override public List<WfCuotas> buscarPorCodigoProceso(Long cp) {
        return repositoryPort.buscarPorCodigoProceso(cp);
    }
    @Override public WfCuotas        guardar(WfCuotas c) {
        return repositoryPort.guardar(c);
    }
    @Override public WfCuotas        buscarPorCodigo(Long c, Long cp) {
        return repositoryPort.buscarPorCodigo(c, cp).orElse(null);
    }
    @Override public void            eliminar(Long c, Long cp) {
        repositoryPort.eliminar(c, cp);
    }
}
