package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfTallasItemServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfTallasItemRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallasItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfTallasItemService implements WfTallasItemServicePortUseCase {

    private final WfTallasItemRepositoryPort repositoryPort;

    public WfTallasItemService(WfTallasItemRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override public Page<WfTallasItem> buscarPorItem(Long ci, Pageable p) {
        return repositoryPort.buscarPorItem(ci, p);
    }
    @Override public List<WfTallasItem>  buscarPorCodigosItem(List<Long> cs) {
        return repositoryPort.buscarPorCodigosItem(cs);
    }
    @Override public WfTallasItem        guardar(WfTallasItem t) {
        return repositoryPort.guardar(t);
    }
    @Override public WfTallasItem        buscarPorCodigo(Long ci, Long ct) {
        return repositoryPort.buscarPorCodigo(ci, ct).orElse(null);
    }
    @Override public void                eliminar(Long ci, Long ct) {
        repositoryPort.eliminar(ci, ct);
    }

}
