package pe.edu.utp.consultas_medicas.security.jwt;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.Instant;

/**
 * Entry point para respuestas cuando una solicitud requiere autenticación.
 
 * Aún no se implementa el formato JSON global (handler), pero este componente permite
 * devolver una respuesta consistente cuando el acceso es rechazado por seguridad.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    /**
     * Maneja casos donde la solicitud no está autenticada.
     *
     * @param request Request HTTP.
     * @param response Respuesta HTTP.
     * @param authException Excepción de autenticación.
     * @throws IOException En caso de fallo de E/S.
     * @throws ServletException En caso de fallo del servlet.
     */
    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException)
            throws IOException, ServletException {

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");

        String body = "{" +
                "\"error\":\"No autorizado\"," +
                "\"status\":401," +
                "\"timestamp\":\"" + Instant.now().toString() + "\"" +
                "}";

        response.getWriter().write(body);
    }
}

