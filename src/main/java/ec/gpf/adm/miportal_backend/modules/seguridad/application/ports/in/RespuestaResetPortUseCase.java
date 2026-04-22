package ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.PreguntaSeguridadDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.RespuestaResetClave;

import java.util.List;

/**
 * INPUT PORT — casos de uso para RespuestaResetClave.
 */

public interface RespuestaResetPortUseCase {
    RespuestaResetClave guardar(RespuestaResetClave respuesta);
    List<RespuestaResetClave> guardarListaRespuestas(List<RespuestaResetClave> lista);
    RespuestaResetClave buscarPorCodigo(Long codigo);
    List<PreguntaSeguridadDto> buscarListaPreguntas(String nombreUsuario);
    List<PreguntaSeguridadDto> buscarListaPreguntasConTexto(String nombreUsuario);
}
