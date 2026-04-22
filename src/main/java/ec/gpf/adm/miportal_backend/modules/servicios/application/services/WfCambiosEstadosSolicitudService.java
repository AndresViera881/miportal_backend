package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CambiosEstadosSolicitudDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCambiosEstadosSolicitudServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfCambiosEstadosSolicitudRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCambiosEstadosSolicitud;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfCambiosEstadosSolicitudService implements WfCambiosEstadosSolicitudServicePortUseCase {

    private final WfCambiosEstadosSolicitudRepositoryPort repositoryPort;

    public WfCambiosEstadosSolicitudService(WfCambiosEstadosSolicitudRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<CambiosEstadosSolicitudDto> buscarEstadosSolicitudResponse(Long codigoSolicitudColaborador) {
        return repositoryPort.buscarEstadosSolicitudResponse(codigoSolicitudColaborador);
    }

    @Override
    public WfCambiosEstadosSolicitud guardar(WfCambiosEstadosSolicitud cambio) {
        return repositoryPort.guardar(cambio);
    }

    @Override
    public List<WfCambiosEstadosSolicitud> buscarEstadosSolicitud(Long codigoSolicitudColaborador) {
        return repositoryPort.buscarEstadosSolicitud(codigoSolicitudColaborador);
    }

    @Override
    public List<WfCambiosEstadosSolicitud> buscarEstadosPorSolicitud(List<Long> codigosSolicitudes) {
        return repositoryPort.buscarEstadosPorSolicitud(codigosSolicitudes);
    }
}
