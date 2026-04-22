package ec.gpf.adm.miportal_backend.shared.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class PrefacturaConfig {
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
