package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CelularesItemsDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCelularesItemServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfCelularesItemRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelularesItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfCelularesItemService implements WfCelularesItemServicePortUseCase {

    private final WfCelularesItemRepositoryPort repositoryPort;

    public WfCelularesItemService(WfCelularesItemRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override public WfCelularesItem guardar(WfCelularesItem c) {
        return repositoryPort.guardar(c);
    }

    @Override public WfCelularesItem         buscarPorCodigo(Long ci, Long cc) {
        return repositoryPort.buscarPorCodigo(ci, cc).orElse(null);
    }

    @Override public void                    eliminar(Long ci, Long cc) {
        repositoryPort.eliminar(ci, cc);
    }

    @Override public List<WfCelularesItem> guardarListaCelularesItem(Iterable<WfCelularesItem> l) {
        return repositoryPort.guardarListaCelularesItem(l);
    }

    @Override public Page<CelularesItemsDto> listarCelularesPorPlan(Long ci, Pageable p) {
        return repositoryPort.listarCelularesPorPlan(ci, p);
    }

    @Override public List<CelularesItemsDto> listarCelularesPorPlan(Long ci) {
        return repositoryPort.listarCelularesPorPlan(ci);
    }

    @Override public void                    actualizarDisponibilidad(Long cc, Long ci, Long cel, String nd) {
        repositoryPort.actualizarDisponibilidad(cc, ci, cel, nd);
    }
}
