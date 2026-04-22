package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfDetalleAsignacionServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfDetalleAsignacionRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfDetalleAsignacion;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfDetalleAsignacionService implements WfDetalleAsignacionServicePortUseCase {

    private final WfDetalleAsignacionRepositoryPort repositoryPort;

    public WfDetalleAsignacionService(WfDetalleAsignacionRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<WfDetalleAsignacion> guardarListaColaboradores(Iterable<WfDetalleAsignacion> lista) {
        return repositoryPort.guardarListaColaboradores(lista);
    }

    @Override
    public void eliminarDetalleAsignacion(Long codigoAsignacion) {
        repositoryPort.eliminarDetalleAsignacion(codigoAsignacion);
    }

}
