package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfAsignacionSupervisorServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfAsignacionSupervisorRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfAsignacionSupervisor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfAsignacionSupervisorService implements WfAsignacionSupervisorServicePortUseCase{

    private final WfAsignacionSupervisorRepositoryPort repositoryPort;

    public WfAsignacionSupervisorService(WfAsignacionSupervisorRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public WfAsignacionSupervisor guardar(WfAsignacionSupervisor asignacion) {
        return repositoryPort.guardar(asignacion);
    }

    @Override
    public WfAsignacionSupervisor buscarPorCodigo(Long codigo) {
        return repositoryPort.buscarPorCodigo(codigo).orElse(null);
    }

    @Override
    public Page<WfAsignacionSupervisor> buscarFiltrosBusqueda(String nombre, List<String> estadosFiltros, Pageable pageable) {
        return repositoryPort.buscarFiltrosBusqueda(nombre, estadosFiltros, pageable);
    }

    @Override
    public void eliminar(Long codigo) {
        repositoryPort.eliminar(codigo);
    }
}
