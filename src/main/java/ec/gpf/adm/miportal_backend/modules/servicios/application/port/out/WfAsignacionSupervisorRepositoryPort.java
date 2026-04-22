package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfAsignacionSupervisor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfAsignacionSupervisorRepositoryPort {
    WfAsignacionSupervisor guardar(WfAsignacionSupervisor asignacion);
    Optional<WfAsignacionSupervisor> buscarPorCodigo(Long codigo);
    Page<WfAsignacionSupervisor> buscarFiltrosBusqueda(String nombre, List<String> estadosFiltros, Pageable pageable);
    void                            eliminar(Long codigo);
}
