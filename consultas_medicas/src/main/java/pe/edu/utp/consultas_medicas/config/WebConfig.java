package pe.edu.utp.consultas_medicas.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

/**
 * Configuración de CORS para el API.
 
 * Permite solicitudes desde el frontend en Angular (localhost:4200).
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Configuration
public class WebConfig {

    /**
     * Origens permitidos.
     */
    @Value("${spring.mvc.cors.allowed-origins}")
    private String allowedOrigins;

    /**
     * Configuración de CORS.
     *
     * @return Fuente de configuración CORS.
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of(allowedOrigins.split(",")));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}