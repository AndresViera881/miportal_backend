package ec.gpf.adm.miportal_backend.modules.seguridad.application.services;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.PreguntaSeguridadDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.RespuestaResetPortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out.RespuestaResetClaveRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.RespuestaResetClave;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RespuestaResetClaveService implements RespuestaResetPortUseCase {

    private final RespuestaResetClaveRepositoryPort respuestaResetClaveRepositoryPort;

    public RespuestaResetClaveService(RespuestaResetClaveRepositoryPort respuestaResetClaveRepositoryPort) {
        this.respuestaResetClaveRepositoryPort = respuestaResetClaveRepositoryPort;
    }

    @Override
    public RespuestaResetClave guardar(RespuestaResetClave respuesta) {
        return respuestaResetClaveRepositoryPort.save(respuesta);
    }

    @Override
    public List<RespuestaResetClave> guardarListaRespuestas(List<RespuestaResetClave> lista) {
        return respuestaResetClaveRepositoryPort.saveAll(lista);
    }

    @Override
    public RespuestaResetClave buscarPorCodigo(Long codigo) {
        return respuestaResetClaveRepositoryPort.findById(codigo);
    }

    @Override
    public List<PreguntaSeguridadDto> buscarListaPreguntas(String nombreUsuario) {
        return respuestaResetClaveRepositoryPort.buscarPreguntasPorUsuario(nombreUsuario);
    }

    @Override
    public List<PreguntaSeguridadDto> buscarListaPreguntasConTexto(String nombreUsuario) {
        return respuestaResetClaveRepositoryPort.buscarPreguntasPorUsuarioConTexto(nombreUsuario);
    }
}
