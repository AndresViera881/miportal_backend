package ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.PreguntaSeguridadDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.RespuestaResetClave;

import java.util.List;

/**
 * OUTPUT PORT — persistencia para RespuestaResetClave.
 */

public interface RespuestaResetClaveRepositoryPort {
    RespuestaResetClave save(RespuestaResetClave respuesta);
    List<RespuestaResetClave> saveAll(List<RespuestaResetClave> respuestas);
    RespuestaResetClave findById(Long codigo);
    List<PreguntaSeguridadDto> buscarPreguntasPorUsuario(String nombreUsuario);
    List<PreguntaSeguridadDto> buscarPreguntasPorUsuarioConTexto(String nombreUsuario);
}
