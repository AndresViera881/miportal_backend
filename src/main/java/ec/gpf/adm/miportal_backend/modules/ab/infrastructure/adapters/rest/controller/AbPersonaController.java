package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.ab.application.port.in.AbPersonaServicePort;
import ec.gpf.adm.miportal_backend.modules.ab.application.services.ObtenerPersonaPorIdentificacionService;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbPersona;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.rest.dto.mapper.AbDtoMapper;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * REST controller para Persona.
 * Original mapping: /api/personas
 * Preserva exactamente los endpoints, HTTP status y estructura de respuesta del original.
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/personas")
public class AbPersonaController {
    private static final Logger logger = LoggerFactory.getLogger(AbPersonaController.class);

    private final AbPersonaServicePort abPersonaServicePort;
    private final AbDtoMapper mapper;

    public AbPersonaController(AbPersonaServicePort abPersonaServicePort,
                               AbDtoMapper mapper) {
        this.abPersonaServicePort = abPersonaServicePort;
        this.mapper               = mapper;
    }

    /** GET /api/personas/personasByIdentification/{identification} */
    @GetMapping("/personasByIdentification/{identification}")
    public ResponseEntity<?> showByIdentification(@PathVariable String identification) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            AbPersona persona = abPersonaServicePort.findByIdentificacion(identification);
            if (persona == null) {
                response.setDato(null);
                response.setMensaje("La persona con la identificación "
                        + identification + " no existe en la base de datos");
                response.setError(null);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
            response.setDato(mapper.toDto(persona));
            response.setMensaje("Información cargada exitósamente");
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
