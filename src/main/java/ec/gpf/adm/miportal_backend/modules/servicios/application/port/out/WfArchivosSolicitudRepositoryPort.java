package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ResponseArchivosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfArchivosSolicitud;

import java.util.List;
import java.util.Optional;

public interface WfArchivosSolicitudRepositoryPort {
    WfArchivosSolicitud guardar(WfArchivosSolicitud archivo);
    List<WfArchivosSolicitud> buscarContenidoListaCodigo(List<String> listaCodigos);
    List<ResponseArchivosDto>    buscarPorCodigoSolicitud(Long codigoSolicitudColaborador);
    void                         borrarArchivosSolicitud(Long codigoSolicitudColaborador);
    Optional<WfArchivosSolicitud> buscarPorId(Long id);
    void                         validarArchivo(Long codigoArchivo, String validacion, String usuarioValidacion);
}
