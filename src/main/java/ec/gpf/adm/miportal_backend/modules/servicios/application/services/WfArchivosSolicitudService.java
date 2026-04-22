package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ResponseArchivosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfArchivosSolicitudServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfArchivosSolicitudRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfArchivosSolicitud;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfArchivosSolicitudService implements WfArchivosSolicitudServicePortUseCase {

    private final WfArchivosSolicitudRepositoryPort repositoryPort;

    public WfArchivosSolicitudService(WfArchivosSolicitudRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public WfArchivosSolicitud guardar(WfArchivosSolicitud archivo) {
        return repositoryPort.guardar(archivo);
    }

    @Override
    public List<WfArchivosSolicitud> buscarContenidoListaCodigo(List<String> listaCodigos) {
        return repositoryPort.buscarContenidoListaCodigo(listaCodigos);
    }

    @Override
    public List<ResponseArchivosDto> buscarPorCodigoSolicitud(Long codigoSolicitudColaborador) {
        return repositoryPort.buscarPorCodigoSolicitud(codigoSolicitudColaborador);
    }

    @Override
    public void borrarArchivosSolicitud(Long codigoSolicitudColaborador) {
        repositoryPort.borrarArchivosSolicitud(codigoSolicitudColaborador);
    }

    @Override
    public WfArchivosSolicitud buscarPorId(Long id) {
        return repositoryPort.buscarPorId(id).orElse(null);
    }

    @Override
    public void validarArchivo(Long codigoArchivo, String validacion, String usuarioValidacion) {
        repositoryPort.validarArchivo(codigoArchivo, validacion, usuarioValidacion);
    }
}
