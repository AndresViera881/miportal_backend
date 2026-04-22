package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.controller;

import ec.gpf.adm.miportal_backend.modules.ab.application.port.in.AbImagenServicePort;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagen;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.LoginDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.PreguntaSeguridadDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.ParametroPortalPortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.RespuestaResetPortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.UsuarioPortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.ParametroPortal;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request.LoginRequest;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request.RespuestasSeguridadRequest;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.services.RecaptchaService;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import net.minidev.json.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Controller de autenticación.
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/auth/user")
public class AutenticacionController {
    private static final Logger logger = LoggerFactory.getLogger(AutenticacionController.class);

    @Value("${URL_LOGIN}")                   private String URL_LOGIN;
    @Value("${URL_RECOVERY_PASSWORD}")       private String URL_RECOVERY_PASSWORD;
    @Value("${CLIENT_ID}")                   private String CLIENT_ID;
    @Value("${CLIENT_SECRET}")               private String CLIENT_SECRET;
    @Value("${REALM_NAME}")                  private String REALM_NAME;
    @Value("${URL_CHANGE_PASSWORD_INTERN}")  private String URL_CHANGE_PASSWORD_INTERN;
    @Value("${URL_CLOSE_SESSION}")           private String URL_CLOSE_SESSION;
    @Value("${PARAM_ACTIVACION_RECAPTCHA}")  private String PARAM_ACTIVACION_RECAPTCHA;

    private final UsuarioPortUseCase         usuarioPortUseCase;
    private final RespuestaResetPortUseCase  respuestaResetPortUseCase;
    private final ParametroPortalPortUseCase parametroPortalPortUseCase;

    @Autowired private AbImagenServicePort abImagenServicePort;   // UseCase del módulo ab
    @Autowired private RecaptchaService recaptchaService;      // servicio técnico (no UseCase de negocio)

    HttpClient client     = HttpClient.newHttpClient();
    HttpClient httpClient = HttpClient.newBuilder().version(HttpClient.Version.HTTP_2).build();

    public AutenticacionController(UsuarioPortUseCase usuarioPortUseCase,
                                   RespuestaResetPortUseCase respuestaResetPortUseCase,
                                   ParametroPortalPortUseCase parametroPortalPortUseCase) {
        this.usuarioPortUseCase         = usuarioPortUseCase;
        this.respuestaResetPortUseCase  = respuestaResetPortUseCase;
        this.parametroPortalPortUseCase = parametroPortalPortUseCase;
    }

    /** POST /auth/user/login — en whitelist */
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest loginRequest,
            @RequestParam(name = "g-recaptcha-response") String captcha) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        boolean captchaValid;

        ParametroPortal paramActivacion =
                parametroPortalPortUseCase.buscarPorCodigo(Long.valueOf(PARAM_ACTIVACION_RECAPTCHA));

        captchaValid = (paramActivacion.getValor() == 1)
                ? recaptchaService.validateRecaptcha(captcha)
                : true;

        if (!captchaValid) {
            response.setMensaje("Error de validación de recaptcha!");
            response.setError("Error de validación de recaptcha!");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        try {
            Map<String, String> parameters = new HashMap<>();
            parameters.put("client_id",     CLIENT_ID);
            parameters.put("client_secret", CLIENT_SECRET);
            parameters.put("realm_name",    REALM_NAME);
            parameters.put("username",      loginRequest.getUsuario());
            parameters.put("password",      loginRequest.getContrasenia());

            String form = parameters.entrySet().stream()
                    .map(e -> e.getKey() + "=" + URLEncoder.encode(e.getValue(), StandardCharsets.UTF_8))
                    .collect(Collectors.joining("&"));

            HttpRequest request = HttpRequest.newBuilder()
                    .POST(HttpRequest.BodyPublishers.ofString(form))
                    .uri(URI.create(URL_LOGIN))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .build();

            HttpResponse<?> responseReq = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (responseReq.statusCode() == 200) {
                List<PreguntaSeguridadDto> listaPreguntas =
                        respuestaResetPortUseCase.buscarListaPreguntas(loginRequest.getUsuario());

                JSONObject jsonObject = (JSONObject) new JSONParser().parse(responseReq.body().toString());
                jsonObject.put("preguntasSeg", listaPreguntas != null && !listaPreguntas.isEmpty());

                // Usa domain model AbImagen — no AbImagenesEntity
                AbImagen imagen = abImagenServicePort.findOneByUsername(loginRequest.getUsuario());
                if (imagen != null) {
                    jsonObject.put("imagen",       imagen.getImagen());
                    jsonObject.put("imagenCodigo", imagen.getId().getCodigo());
                }
                response.setDato(jsonObject);
            } else {
                response.setMensaje("Credenciales inválidas.");
                response.setError(responseReq.body().toString());
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error!");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        } catch (IOException | InterruptedException | ParseException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error!");
            response.setError(e.getMessage().concat(": "));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }

        response.setMensaje("Se ha obtenido el token exitósamente!");
        response.setError(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /** POST /auth/user/recovery-password — en whitelist */
    @PostMapping("/recovery-password")
    public ResponseEntity<?> recoverPassword(@RequestBody LoginRequest loginRequest) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            String json = "{\"username\":\"" + loginRequest.getUsuario() + "\"}";
            HttpRequest request = HttpRequest.newBuilder()
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .uri(URI.create(URL_RECOVERY_PASSWORD))
                    .header("Content-Type", "application/json")
                    .build();
            HttpResponse<?> responseReq = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (responseReq.statusCode() == 200) {
                LoginDto respuestaUsuario = usuarioPortUseCase.buscarUsuario(loginRequest.getUsuario());
                JSONObject jsonObject = new JSONObject();
                if (respuestaUsuario != null) {
                    jsonObject.put("identificacion",
                            Objects.equals(loginRequest.getIdentificacion(), respuestaUsuario.getIdentificacion()));
                }
                response.setDato(jsonObject);
            } else {
                response.setMensaje("Credenciales inválidas.");
                response.setError(responseReq.body().toString());
                HttpStatus status = responseReq.statusCode() == 404 ? HttpStatus.NOT_FOUND : HttpStatus.UNAUTHORIZED;
                return ResponseEntity.status(status).body(response);
            }
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error!");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        } catch (IOException | InterruptedException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error!");
            response.setError(e.getMessage().concat(": "));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
        response.setMensaje("Se ha obtenido el token exitósamente!");
        response.setError(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /** POST /auth/user/validarRespuestas/{nombreUsuario} — en whitelist */
    @PostMapping("/validarRespuestas/{nombreUsuario}")
    public ResponseEntity<?> validarRespuestas(
            @PathVariable String nombreUsuario,
            @RequestBody List<RespuestasSeguridadRequest> respuestasEnviadas) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<PreguntaSeguridadDto> listaBd =
                    respuestaResetPortUseCase.buscarListaPreguntasConTexto(nombreUsuario);

            for (RespuestasSeguridadRequest enviada : respuestasEnviadas) {
                for (PreguntaSeguridadDto bd : listaBd) {
                    if (enviada.getCodigoPregunta().equals(bd.getCodigoPregunta())) {
                        enviada.setValido(enviada.getValorTexto().equals(bd.getValorTexto()));
                    }
                }
            }
            response.setDato(respuestasEnviadas);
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

    /** POST /auth/user/change-password-intern — en whitelist */
    @PostMapping("/change-password-intern")
    public ResponseEntity<?> changePasswordIntern(@RequestBody LoginRequest loginRequest) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            String json = "{" +
                    "\"username\"   :\"" + loginRequest.getUsuario()    + "\"," +
                    "\"newPassword\":\"" + loginRequest.getContrasenia() + "\"," +
                    "\"temporal\"   :"  + loginRequest.getTemporal()    + "}";

            HttpRequest request = HttpRequest.newBuilder()
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .uri(URI.create(URL_CHANGE_PASSWORD_INTERN))
                    .header("Content-Type", "application/json")
                    .build();
            HttpResponse<?> responseReq = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (responseReq.statusCode() == 200) {
                JSONObject jsonObject = (JSONObject) new JSONParser().parse(responseReq.body().toString());
                jsonObject.put("valido", true);
                response.setDato(jsonObject);
            } else {
                response.setMensaje("Hubo error.");
                response.setError(responseReq.body().toString());
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error 404!");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        } catch (IOException | InterruptedException | ParseException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error!");
            response.setError(e.getMessage().concat(": "));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
        response.setMensaje("Se ha obtenido el token exitósamente!");
        response.setError(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /** GET /auth/user/cerrarSesiones/{nombreUsuario} */
    @GetMapping("/cerrarSesiones/{nombreUsuario}")
    public ResponseEntity<?> cerrarSesiones(@PathVariable String nombreUsuario) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            String url = URL_CLOSE_SESSION + URLEncoder.encode(nombreUsuario, StandardCharsets.UTF_8);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Accept", "application/json")
                    .GET()
                    .build();
            HttpResponse<String> responseReq = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (responseReq.statusCode() == 200) {
                JSONObject jsonObject = (JSONObject) new JSONParser().parse(responseReq.body().toString());
                response.setDato(jsonObject);
                response.setMensaje("Cierre de sesiones, exitosa");
                response.setError(null);
            } else {
                response.setMensaje("Error al intentar cerrar las sesiones:");
                response.setError("No tiene sesiones activas");
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Exception cierre de sesiones: " + e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al intentar cerrar las sesiones");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /** Uso interno — cierre de sesión programático. */
    public void cerrarSesion(String idSession, String token) {
        try {
            URL url = new URL(URL_CLOSE_SESSION + idSession);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("DELETE");
            conn.setRequestProperty("Authorization", "Bearer " + token);
            conn.setRequestProperty("Accept", "application/json");
            int code = conn.getResponseCode();
            logger.info("Borrar session - código: " + code);
            conn.disconnect();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
