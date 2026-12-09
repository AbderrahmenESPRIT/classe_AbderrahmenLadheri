package tn.esprit.backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * CORS : remplace les @CrossOrigin("*") des controleurs (signales par SonarQube).
 * Au lieu d'autoriser N'IMPORTE QUEL site a appeler l'API, on autorise seulement les origines
 * listees dans application.properties (propriete app.cors.allowed-origins).
 * En production (Docker), le frontend passe par le proxy Nginx (/api) : meme origine, pas besoin de CORS.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    private final String[] allowedOrigins;

    public CorsConfig(@Value("${app.cors.allowed-origins}") String[] allowedOrigins) {
        this.allowedOrigins = allowedOrigins;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins(allowedOrigins)
                .allowedMethods("GET", "POST", "PUT", "DELETE");
    }
}
