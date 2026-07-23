package pe.edu.utp.consultas_medicas.security.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import pe.edu.utp.consultas_medicas.security.jwt.JwtTokenProvider;

import java.io.IOException;
import java.util.List;

/**
 * Filtro JWT para autenticación stateless.
 
 * Intercepta cada request, extrae el token del header Authorization, valida el token
 * y, si es correcto, establece la autenticación en el {@code SecurityContext}.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    /**
     * Proveedor de tokens JWT.
     */
    private final JwtTokenProvider jwtTokenProvider;

    /**
     * Construye el filtro de autenticación JWT.
     *
     * @param jwtTokenProvider Proveedor para validar y extraer datos del token.
     */
    public JwtAuthenticationFilter(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    /**
     * Aplica autenticación JWT por cada request.
     *
     
     * El filtro busca un header con formato: {@code Authorization: Bearer <token>}.
     
     *
     * @param request Request HTTP entrante.
     * @param response Respuesta HTTP.
     * @param filterChain Chain del filtro.
     * @throws ServletException En caso de error del servlet.
     * @throws IOException En caso de error de E/S.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // Las peticiones OPTIONS (preflight CORS) no llevan token, las dejamos pasar
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            filterChain.doFilter(request, response);
            return;
        }

        String authorizationHeader = request.getHeader("Authorization");

        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authorizationHeader.substring("Bearer ".length());

        if (!jwtTokenProvider.validarToken(token)) {
            filterChain.doFilter(request, response);
            return;
        }

        String username = jwtTokenProvider.obtenerUsername(token);
        List<String> roles = jwtTokenProvider.obtenerRoles(token);

        var authorities = roles.stream()
                .map(SimpleGrantedAuthority::new)
                .toList();

        var authentication = new UsernamePasswordAuthenticationToken(username, null, authorities);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        filterChain.doFilter(request, response);
    }

}

