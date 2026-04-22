package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.rest.PrefacturaJdeDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.ParametroPortalPortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.ParametroPortal;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;

/**
 * REST controller para generación de prefactura JDE.
 * Original mapping: /api/prefactura
 *
 * Este controller NO tiene servicio BPM propio:
 *   - Usa ParametroPortalServicePort (módulo seguridad) para leer credenciales.
 *   - Usa RestTemplate para llamar al servicio externo JDE.
 *
 * PrefacturaService y PrefacturaJdeImpl estaban vacíos en el original,
 * por lo que no se migran — el controller es un adaptador HTTP puro.
 */

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/prefactura")
public class PrefacturaJdeController {

    private static final Logger logger = LoggerFactory.getLogger(PrefacturaJdeController.class);

    @Value("${URLPREFACTURAJDE}")  private String URLPREFACTURAJDE;
    @Value("${PARAM_PREFACTURA}")  private String PARAM_PREFACTURA;

    // Puerto del módulo seguridad — ya migrado
    private final ParametroPortalPortUseCase parametroPortalPortUseCase;
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public PrefacturaJdeController(ParametroPortalPortUseCase parametroPortalPortUseCase,
                                   RestTemplate restTemplate) {
        this.parametroPortalPortUseCase = parametroPortalPortUseCase;
        this.restTemplate               = restTemplate;
    }

    /**
     * POST /api/prefactura/generarPrefactura
     * Lee credenciales JDE del parámetro del sistema, construye la cabecera
     * Basic Auth y delega la llamada al servicio externo JDE.
     */
    @PostMapping("/generarPrefactura")
    public ResponseEntity<?> generarPrefactura(@Valid @RequestBody PrefacturaJdeDto data) {
        InfoTransactionEntity respuesta = new InfoTransactionEntity();
        JsonNode jsonLocal = null;

        // Lee credenciales JDE desde WF_PARAMETROS_NUESTRO_PORTAL
        ParametroPortal parametro = parametroPortalPortUseCase.buscarPorCodigo(Long.valueOf(PARAM_PREFACTURA));
        String datoCredenciales = parametro.getTexto();

        if (!contieneComa(datoCredenciales)) {
            respuesta.setDato(null);
            respuesta.setMensaje("Imposible establecer credenciales JDE");
            respuesta.setError("Revise parámetros del sistema. " +
                    "Asegúrese que el formato de registro de credenciales JDE sea: username,password");
            return new ResponseEntity<>(respuesta, HttpStatus.NOT_IMPLEMENTED);
        }

        String[] partes      = datoCredenciales.split(",");
        String   usuarioJde  = partes[0];
        String   passwordJde = partes[1];

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
            headers.setBasicAuth(usuarioJde, passwordJde);

            HttpEntity<PrefacturaJdeDto> entity = new HttpEntity<>(data, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(
                    URLPREFACTURAJDE, entity, String.class);

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                try {
                    jsonLocal = objectMapper.readTree(response.getBody());
                } catch (JsonProcessingException e) {
                    respuesta.setDato(null);
                    respuesta.setMensaje("Error al parsear la respuesta JSON");
                    respuesta.setError(e.getOriginalMessage());
                    return new ResponseEntity<>(respuesta, HttpStatus.BAD_GATEWAY);
                }
                respuesta.setDato(jsonLocal);
                respuesta.setMensaje("OK");
                respuesta.setError(null);
                return new ResponseEntity<>(respuesta, HttpStatus.OK);
            } else {
                respuesta.setDato(null);
                respuesta.setMensaje("El servidor respondió sin body");
                respuesta.setError(null);
                return new ResponseEntity<>(respuesta, response.getStatusCode());
            }

        } catch (HttpClientErrorException | HttpServerErrorException ex) {
            try {
                String errorBody = ex.getResponseBodyAsString();
                JsonNode errorJson = objectMapper.readTree(errorBody);

                // Credenciales inválidas → 403 Forbidden
                if (ex.getStatusCode() == HttpStatus.FORBIDDEN) {
                    String mensajeError = errorJson.has("message")
                            ? errorJson.get("message").asText()
                            : "Acceso denegado por credenciales inválidas";
                    respuesta.setDato(null);
                    respuesta.setMensaje("Error de autenticación");
                    respuesta.setError(mensajeError);
                    return new ResponseEntity<>(respuesta, HttpStatus.FORBIDDEN);
                }

                // Errores de negocio JDE — navegación por el árbol de errores
                JsonNode errorsNode = errorJson
                        .path("message")
                        .path("ServiceRequest: Creacion_PreFactura_Empleados")
                        .path("JAS Response")
                        .path("fs_P4210_W4210A")
                        .path("errors");

                String errorLocal;
                if (errorsNode.isArray() && errorsNode.size() > 0) {
                    JsonNode firstError = errorsNode.get(0);
                    errorLocal = firstError.path("TITLE").asText()
                            + " - " + firstError.path("DESC").asText();
                } else {
                    errorLocal = "Error desconocido en la respuesta del servicio externo";
                }
                respuesta.setDato(null);
                respuesta.setMensaje("Error desde servicio externo");
                respuesta.setError(errorLocal);
                return new ResponseEntity<>(respuesta, ex.getStatusCode());

            } catch (JsonProcessingException e) {
                respuesta.setDato(null);
                respuesta.setMensaje("Error al parsear el body de error");
                respuesta.setError(e.getOriginalMessage());
                return new ResponseEntity<>(respuesta, ex.getStatusCode());
            }

        } catch (Exception e) {
            logger.error(e.getMessage());
            respuesta.setDato(null);
            respuesta.setMensaje("Error al consumir el servicio externo");
            respuesta.setError(e.getMessage());
            return new ResponseEntity<>(respuesta, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ── Helper ─────────────────────────────────────────────────────────────

    private static boolean contieneComa(String texto) {
        return texto != null && texto.contains(",");
    }
}
