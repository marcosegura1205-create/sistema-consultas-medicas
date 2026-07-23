package pe.edu.utp.consultas_medicas.security.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * Proveedor de tokens JWT.
 
 * Genera tokens de acceso y permite extraer/validar la información relevante.
 * El token es usado por {@code JwtAuthenticationFilter} para autenticar solicitudes.
 
 *
 
 * Nota: se utiliza un secreto simétrico configurable mediante la propiedad {@code jwt.secret}.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Component
public class JwtTokenProvider {

    /**
     * Secreto compartido para firmar/verificar JWT.
     */
    private final String jwtSecret;

    /**
     * Tiempo de expiración del token en milisegundos.
     */
    private final long jwtExpiration;

    /**
     * Construye el proveedor de tokens JWT.
     *
     * @param jwtSecret Secreto compartido desde configuración.
     * @param jwtExpiration Expiración del token en milisegundos.
     */
    public JwtTokenProvider(
            @Value("${jwt.secret}") String jwtSecret,
            @Value("${jwt.expiration}") long jwtExpiration) {
        this.jwtSecret = jwtSecret;
        this.jwtExpiration = jwtExpiration;
    }

    /**
     * Genera un token JWT firmado.
     
     * Incluye el {@code subject} como username y guarda roles dentro del claim {@code roles}.
     
     *
     * @param username Username del usuario autenticado.
     * @param roles Roles en formato simple (por ejemplo, {@code ROLE_ADMIN}).
     * @return Token JWT listo para ser enviado en el header Authorization.
     */
    public String generarToken(String username, java.util.List<String> roles) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + jwtExpiration);

        SecretKey key = construirClave();

        return Jwts.builder()
                .subject(username)
                .claim("roles", roles)
                .issuedAt(now)
                .expiration(expiry)
                .signWith(key)
                .compact();
    }

    /**
     * Extrae el username (subject) desde el token.
     *
     * @param token Token JWT.
     * @return Username del usuario.
     */
    public String obtenerUsername(String token) {
        Claims claims = obtenerClaims(token);
        return claims.getSubject();
    }

    /**
     * Obtiene los roles desde el claim {@code roles}.
     *
     * @param token Token JWT.
     * @return Lista de roles.
     */
    @SuppressWarnings("unchecked")
    public java.util.List<String> obtenerRoles(String token) {
        Claims claims = obtenerClaims(token);
        Object roles = claims.get("roles");
        if (roles instanceof java.util.List<?> list) {
            return list.stream().map(String::valueOf).toList();
        }
        return java.util.List.of();
    }

    /**
     * Valida que el token sea correcto y no esté expirado.
     *
     * @param token Token JWT.
     * @return {@code true} si el token es válido; {@code false} en caso contrario.
     */
    public boolean validarToken(String token) {
        try {
            obtenerClaims(token);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    /**
     * Obtiene los claims del token, validando firma y expiración.
     *
     * @param token Token JWT.
     * @return Claims decodificados.
     */
    private Claims obtenerClaims(String token) {
        SecretKey key = construirClave();
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * Construye la clave simétrica para el algoritmo HMAC.
     *
     * @return Clave criptográfica.
     */
    private SecretKey construirClave() {
        byte[] keyBytes = jwtSecret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

}

