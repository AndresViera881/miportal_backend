package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.DetalleSolicitudDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfSolicitudesColaboradorDet;

import java.util.List;

public interface WfSolicitudesColaboradorDetServicePortUseCase {
    WfSolicitudesColaboradorDet guardar(WfSolicitudesColaboradorDet det);
    void                                 actualizarDetalleSolicitud(Long codigoSolicitudColaborador, String numeroCelular);
    List<WfSolicitudesColaboradorDet> buscarPorCodigoSolicitud(Long codigoSolicitudColaborador);
    void                                 eliminarDetallesSolicitudCodigo(Long codigoSolicitudColaborador);
    List<DetalleSolicitudDto>            listarDetallePorCodigoSolicitud(Long codigoSolicitudColaborador);
}
