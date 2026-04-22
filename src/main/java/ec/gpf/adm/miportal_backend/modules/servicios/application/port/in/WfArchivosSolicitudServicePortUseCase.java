package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ResponseArchivosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfArchivosSolicitud;

import java.util.List;

public interface WfArchivosSolicitudServicePortUseCase {
    WfArchivosSolicitud guardar(WfArchivosSolicitud archivo);
    List<WfArchivosSolicitud> buscarContenidoListaCodigo(List<String> listaCodigos);
    List<ResponseArchivosDto>    buscarPorCodigoSolicitud(Long codigoSolicitudColaborador);
    void                         borrarArchivosSolicitud(Long codigoSolicitudColaborador);
    WfArchivosSolicitud          buscarPorId(Long id);
    void                         validarArchivo(Long codigoArchivo, String validacion, String usuarioValidacion);
}
