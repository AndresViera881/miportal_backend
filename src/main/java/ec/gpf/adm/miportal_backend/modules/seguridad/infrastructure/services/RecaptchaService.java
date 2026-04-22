package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

/**
 * Servicio técnico de validación de reCAPTCHA v2 de Google.
 * No es un UseCase de negocio — vive en la capa de infraestructura.
 * Se inyecta en AutenticacionController vía @Autowired.
 */
@Service
public class RecaptchaService {
    private static final Logger logger = LoggerFactory.getLogger(RecaptchaService.class);

    @Value("${URL_API_GOOGLE_RECAPTCHA}")    private String URL_API_GOOGLE_RECAPTCHA;
    @Value("${RECAPTCHA_PRIVATE_KEY}")       private String RECAPTCHA_PRIVATE_KEY;

    private final HttpClient client = HttpClient.newHttpClient();

    public boolean validateRecaptcha(String captchaToken) {
        try {
            String params = "secret=" + URLEncoder.encode(RECAPTCHA_PRIVATE_KEY, StandardCharsets.UTF_8)
                    + "&response=" + URLEncoder.encode(captchaToken, StandardCharsets.UTF_8);

            HttpRequest request = HttpRequest.newBuilder()
                    .POST(HttpRequest.BodyPublishers.ofString(params))
                    .uri(URI.create(URL_API_GOOGLE_RECAPTCHA))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            // La API de Google retorna {"success": true/false, ...}
            return response.body().contains("\"success\": true");
        } catch (IOException | InterruptedException e) {
            logger.error("Error validando recaptcha: " + e.getMessage());
            return false;
        }
    }
}
