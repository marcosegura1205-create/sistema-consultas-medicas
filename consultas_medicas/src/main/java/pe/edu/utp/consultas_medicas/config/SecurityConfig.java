package pe.edu.utp.consultas_medicas.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import pe.edu.utp.consultas_medicas.security.filter.JwtAuthenticationFilter;
import pe.edu.utp.consultas_medicas.security.jwt.JwtAuthenticationEntryPoint;

/**
 * Configuración de seguridad basada en JWT.
 
 * Se configura el sistema para que sea stateless (sin sesión) y se protegen endpoints
 * excepto los públicos (por ejemplo, {@code /api/auth/**}).
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    /**
     * Filtro JWT encargado de establecer autenticación en el contexto.
     */
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    /**
     * Entry point encargado de responder cuando la solicitud no está autenticada.
     */
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    /**
     * Construye la configuración de seguridad.
     *
     * @param jwtAuthenticationFilter Filtro JWT.
     * @param jwtAuthenticationEntryPoint Entry point para solicitudes no autenticadas.
     */
    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter,
                           JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.jwtAuthenticationEntryPoint = jwtAuthenticationEntryPoint;
    }

    /**
     * Define el filtro chain de Spring Security.
     
     * - Deshabilita CSRF para APIs.
     * - Habilita CORS vía configuración MVC/propiedades.
     * - Requiere autenticación para endpoints protegidos.
     * - Inserta el filtro JWT antes del filtro estándar.
     
     *
     * @param http HttpSecurity.
     * @return SecurityFilterChain.
     * @throws Exception En caso de errores en configuración.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(handling -> handling
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers(org.springframework.http.HttpMethod.OPTIONS, "/**").permitAll()
                        .anyRequest().authenticated())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}