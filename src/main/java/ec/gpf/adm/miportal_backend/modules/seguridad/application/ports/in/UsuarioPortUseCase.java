package ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.ColaboradorDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.LoginDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.UsuarioDetalleDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.UsuarioFideicomisoDto;

import java.util.List;

/**
 * INPUT PORT — casos de uso expuestos por la capa de aplicación para Usuario.
 * Llamado por los controllers (infrastructure).
 * Implementado por UsuarioService (application).
 */

public interface UsuarioPortUseCase {
    UsuarioDetalleDto getUserResponse(String userName);
    List<ColaboradorDto> buscarColaboradorIdentificacion(String identificacion);
    UsuarioFideicomisoDto obtenerUsuariosFideicomisoCedula(String cedula);
    LoginDto buscarUsuario(String nombreUsuario);
    List<UsuarioFideicomisoDto> obtenerUsuariosFideicomisoCodigo(long codigoPlantilla);
    Double retornarNetoRecibeNominaOctubre(String identificacion, int mes, int anio);
}
