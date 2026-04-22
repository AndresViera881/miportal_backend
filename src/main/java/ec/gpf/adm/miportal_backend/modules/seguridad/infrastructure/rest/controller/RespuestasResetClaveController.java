package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.controller;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.PreguntaSeguridadDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.PreguntaResetClavePortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.RespuestaResetPortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.PreguntaResetClave;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.RespuestaResetClave;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.mapper.PreguntaResetClaveDtoMapper;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request.RespuestasResetClaveRequest;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response.PreguntaResetClaveResponseDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response.PreguntaSeguridadResponseDto;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Original mapping: /api/respuestasResetClave
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/respuestasResetClave")
public class RespuestasResetClaveController {

    private static final Logger logger = LoggerFactory.getLogger(RespuestasResetClaveController.class);

    private final RespuestaResetPortUseCase     respuestaResetPortUseCase;
    private final PreguntaResetClavePortUseCase preguntaResetClavePortUseCase;
    private final PreguntaResetClaveDtoMapper preguntaMapper;

    public RespuestasResetClaveController(RespuestaResetPortUseCase respuestaResetPortUseCase,
                                          PreguntaResetClavePortUseCase preguntaResetClavePortUseCase,
                                          PreguntaResetClaveDtoMapper preguntaMapper) {
        this.respuestaResetPortUseCase     = respuestaResetPortUseCase;
        this.preguntaResetClavePortUseCase = preguntaResetClavePortUseCase;
        this.preguntaMapper                = preguntaMapper;
    }

    /**
     * POST /api/respuestasResetClave/guardar — en whitelist, sin token.
     * Recibe lista de respuestas con codigoPregunta plano (ya no usa WfPreguntasResetClaveEntity).
     */
    @PostMapping("/guardar")
    public ResponseEntity<?> create(@RequestBody List<RespuestasResetClaveRequest> listaRequest) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        List<RespuestaResetClave> lista = new ArrayList<>();

        for (int i = 0; i < listaRequest.size(); i++) {
            RespuestasResetClaveRequest item = listaRequest.get(i);
            RespuestaResetClave domain = new RespuestaResetClave();
            domain.setNombreUsuario(item.getNombreUsuario());
            domain.setCodigo(Long.valueOf(i + 1));
            domain.setCodigoPregunta(item.getCodigoPregunta());   // directo — sin entity JPA
            domain.setValorTexto(item.getValorTexto());
            lista.add(domain);
        }

        try {
            respuestaResetPortUseCase.guardarListaRespuestas(lista);
            response.setDato(null);
            response.setMensaje("El registro ha sido creado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al insertar en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * GET /api/respuestasResetClave/listarPreguntasUsuario/{nombreUsuario} — en whitelist, sin token.
     * Retorna las preguntas del usuario para validación de identidad.
     */
    @GetMapping("/listarPreguntasUsuario/{nombreUsuario}")
    public ResponseEntity<?> listarPreguntasUsuario(@PathVariable String nombreUsuario) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<PreguntaSeguridadDto> lista =
                    respuestaResetPortUseCase.buscarListaPreguntas(nombreUsuario);

            // Convertir a DTO de respuesta — valorTexto se omite intencionalmente
            List<PreguntaSeguridadResponseDto> resultado =
                    preguntaMapper.toPreguntaResponseDtoList(lista);

            response.setDato(resultado);
            response.setMensaje(resultado.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * GET /api/catalogo/preguntasReseteoClave — en whitelist, sin token.
     * Catálogo de todas las preguntas disponibles.
     */
    @GetMapping("/preguntasCatalogo")
    public ResponseEntity<?> listarPreguntasCatalogo() {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<PreguntaResetClave> lista =
                    preguntaResetClavePortUseCase.listarPreguntasResetClave();
            List<PreguntaResetClaveResponseDto> dtoList =
                    preguntaMapper.toDtoList(lista);

            response.setDato(dtoList);
            response.setMensaje(dtoList.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
