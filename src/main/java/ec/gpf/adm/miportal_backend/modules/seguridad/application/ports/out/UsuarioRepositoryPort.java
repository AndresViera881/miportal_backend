package ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.ColaboradorDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.LoginDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.UsuarioDetalleDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.UsuarioFideicomisoDto;

import java.util.List;

/**
 * OUTPUT PORT — lo que la capa de aplicación necesita de persistencia para Usuario.
 * Implementado por UsuarioJpaAdapter (infrastructure).
 */

public interface UsuarioRepositoryPort {

    UsuarioDetalleDto getUserResponse(String userName);

    List<ColaboradorDto> obtenerColaboradorIdentificacion(String identificacion);

    UsuarioFideicomisoDto obtenerUsuariosFideicomisoCedula(String cedula);

    LoginDto buscarUsuario(String nombreUsuario);

    List<UsuarioFideicomisoDto> obtenerUsuariosFideicomisoCodigo(Long codigoPlantilla);

    Double retornarNetoRecibirNominaOctubre(String identificacion, int mes, int anio);
}
