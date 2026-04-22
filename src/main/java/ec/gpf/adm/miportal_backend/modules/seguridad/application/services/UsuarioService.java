package ec.gpf.adm.miportal_backend.modules.seguridad.application.services;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.ColaboradorDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.LoginDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.UsuarioDetalleDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.UsuarioFideicomisoDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.UsuarioPortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out.UsuarioRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de Usuario.
 * Solo depende del output port — nunca toca JPA directamente.
 */

@Service
public class UsuarioService implements UsuarioPortUseCase {

    private final UsuarioRepositoryPort usuarioRepositoryPort;

    public UsuarioService(UsuarioRepositoryPort usuarioRepositoryPort) {
        this.usuarioRepositoryPort = usuarioRepositoryPort;
    }

    @Override
    public UsuarioDetalleDto getUserResponse(String userName) {
        return usuarioRepositoryPort.getUserResponse(userName);
    }

    @Override
    public List<ColaboradorDto> buscarColaboradorIdentificacion(String identificacion) {
        return usuarioRepositoryPort.obtenerColaboradorIdentificacion(identificacion);
    }

    @Override
    public UsuarioFideicomisoDto obtenerUsuariosFideicomisoCedula(String cedula) {
        return usuarioRepositoryPort.obtenerUsuariosFideicomisoCedula(cedula);
    }

    @Override
    public LoginDto buscarUsuario(String nombreUsuario) {
        return usuarioRepositoryPort.buscarUsuario(nombreUsuario);
    }

    @Override
    public List<UsuarioFideicomisoDto> obtenerUsuariosFideicomisoCodigo(long codigoPlantilla) {
        return usuarioRepositoryPort.obtenerUsuariosFideicomisoCodigo(codigoPlantilla);
    }

    @Override
    public Double retornarNetoRecibeNominaOctubre(String identificacion, int mes, int anio) {
        return usuarioRepositoryPort.retornarNetoRecibirNominaOctubre(identificacion, mes, anio);
    }
}
