package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CambiosEstadosSolicitudDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCambiosEstadosSolicitud;

import java.util.List;

public interface WfCambiosEstadosSolicitudRepositoryPort {
    List<CambiosEstadosSolicitudDto> buscarEstadosSolicitudResponse(Long codigoSolicitudColaborador);
    WfCambiosEstadosSolicitud guardar(WfCambiosEstadosSolicitud cambio);
    List<WfCambiosEstadosSolicitud>   buscarEstadosSolicitud(Long codigoSolicitudColaborador);
    List<WfCambiosEstadosSolicitud>   buscarEstadosPorSolicitud(List<Long> codigosSolicitudes);
}
