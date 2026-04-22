package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.DetalleSolicitudDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfSolicitudesColaboradorDetServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfSolicitudesColaboradorDetRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfSolicitudesColaboradorDet;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfSolicitudesColaboradorDetService implements WfSolicitudesColaboradorDetServicePortUseCase {

    private final WfSolicitudesColaboradorDetRepositoryPort repositoryPort;

    public WfSolicitudesColaboradorDetService(WfSolicitudesColaboradorDetRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public WfSolicitudesColaboradorDet guardar(WfSolicitudesColaboradorDet det) {
        return repositoryPort.guardar(det);
    }

    @Override
    public void actualizarDetalleSolicitud(Long codigoSolicitudColaborador, String numeroCelular) {
        repositoryPort.actualizarDetalleSolicitud(codigoSolicitudColaborador, numeroCelular);
    }

    @Override
    public List<WfSolicitudesColaboradorDet> buscarPorCodigoSolicitud(Long codigoSolicitudColaborador) {
        return repositoryPort.buscarPorCodigoSolicitud(codigoSolicitudColaborador);
    }

    @Override
    public void eliminarDetallesSolicitudCodigo(Long codigoSolicitudColaborador) {
        repositoryPort.eliminarDetallesSolicitudCodigo(codigoSolicitudColaborador);
    }

    @Override
    public List<DetalleSolicitudDto> listarDetallePorCodigoSolicitud(Long codigoSolicitudColaborador) {
        return repositoryPort.listarDetallePorCodigoSolicitud(codigoSolicitudColaborador);
    }
}
