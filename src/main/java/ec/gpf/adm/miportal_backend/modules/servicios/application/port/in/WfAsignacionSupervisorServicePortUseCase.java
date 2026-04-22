package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfAsignacionSupervisor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WfAsignacionSupervisorServicePortUseCase {
    WfAsignacionSupervisor guardar(WfAsignacionSupervisor asignacion);
    WfAsignacionSupervisor  buscarPorCodigo(Long codigo);
    Page<WfAsignacionSupervisor> buscarFiltrosBusqueda(String nombre, List<String> estadosFiltros, Pageable pageable);
    void                    eliminar(Long codigo);
}
