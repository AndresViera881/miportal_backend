package ec.gpf.adm.miportal_backend.shared.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.web.session.HttpSessionEventPublisher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public HttpSessionEventPublisher httpSessionEventPublisher() {
        return new HttpSessionEventPublisher();
    }
    private static final String[] AUTH_WHITELIST = {
            "/auth/**",
            "/auth/user/login",
            "/auth/user/recovery-password",
            //"/auth/user/change-password",
            "/auth/user/change-password-intern",
            "/api/respuestasResetClave/listarPreguntasUsuario/{nombreUsuario}",
            "/api/respuestasResetClave/guardar",
            "/auth/user/validarRespuestas/{nombreUsuario}",
            "/api/parametrosNuestroPortal/porCodigo/{codigo}",
            "/api/catalogo/preguntasReseteoClave"
    };
    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return (web) -> web.ignoring().requestMatchers(AUTH_WHITELIST);
    }
}
