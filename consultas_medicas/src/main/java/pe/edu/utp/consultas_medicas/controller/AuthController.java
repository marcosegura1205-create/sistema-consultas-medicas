package pe.edu.utp.consultas_medicas.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.utp.consultas_medicas.dto.request.LoginRequest;
import pe.edu.utp.consultas_medicas.dto.response.AuthResponse;
import pe.edu.utp.consultas_medicas.service.UsuarioService;

/**
 * Controlador de autenticación.
 
 * Exponte endpoints públicos para iniciar sesión y obtener un token JWT.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    /**
     * Servicio de usuarios.
     */
    private final UsuarioService usuarioService;

    /**
     * Construye el controlador.
     *
     * @param usuarioService Servicio de usuarios.
     */
    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Inicia sesión y genera un token JWT.
     
     * Endpoint público: no requiere autenticación previa.
     
     *
     * @param request DTO con username y password.
     * @return {@link AuthResponse} con token JWT y datos del usuario.
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(usuarioService.login(request.getUsername(), request.getPassword()));
    }
}

