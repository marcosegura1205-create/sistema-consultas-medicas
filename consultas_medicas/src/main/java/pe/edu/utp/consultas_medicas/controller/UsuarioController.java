package pe.edu.utp.consultas_medicas.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.utp.consultas_medicas.dto.request.UsuarioRequest;
import pe.edu.utp.consultas_medicas.dto.response.UsuarioResponse;
import pe.edu.utp.consultas_medicas.service.UsuarioService;

import java.util.List;

/**
 * REST Controller para gestionar usuarios.
 
 * Endpoints para CRUD de usuarios del sistema.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    /**
     * Servicio de usuarios.
     */
    private final UsuarioService usuarioService;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param usuarioService Servicio de usuarios.
     */
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Lista todos los usuarios.
     
     * Solo accesible por ADMIN.
     
     *
     * @return Lista de usuarios.
     */
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UsuarioResponse>> listar() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    /**
     * Busca un usuario por ID.
     
     * Solo accesible por ADMIN.
     
     *
     * @param id ID del usuario.
     * @return Datos del usuario.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UsuarioResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }

    /**
     * Crea un nuevo usuario.
     
     * Solo accesible por ADMIN.
     
     *
     * @param request Datos del usuario.
     * @return Usuario creado.
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UsuarioResponse> crear(@Valid @RequestBody UsuarioRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.crear(request));
    }

    /**
     * Actualiza un usuario existente.
     
     * Solo accesible por ADMIN.
     
     *
     * @param id      ID del usuario.
     * @param request Nuevos datos.
     * @return Usuario actualizado.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UsuarioResponse> actualizar(@PathVariable Long id, @Valid @RequestBody UsuarioRequest request) {
        return ResponseEntity.ok(usuarioService.actualizar(id, request));
    }

    /**
     * Cambia la contraseña de un usuario.
     
     * Solo accesible por ADMIN.
     
     *
     * @param id       ID del usuario.
     * @param request Request con la nueva contraseña.
     * @return Usuario actualizado.
     */
    @PutMapping("/{id}/cambiar-password")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UsuarioResponse> cambiarPassword(
            @PathVariable Long id,
            @RequestBody java.util.Map<String, String> request) {
        String password = request.get("password");
        return ResponseEntity.ok(usuarioService.cambiarPassword(id, password));
    }

    /**
     * Desactiva un usuario.
     
     * Solo accesible por ADMIN.
     
     *
     * @param id ID del usuario.
     * @return Usuario deactivateado.
     */
    @PutMapping("/{id}/desactivar")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UsuarioResponse> desactivar(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.desactivar(id));
    }

    /**
     * Activa un usuario previamente desactivado.
     *
     * Solo accesible por ADMIN.
     *
     * @param id ID del usuario.
     * @return Usuario activado.
     */
    @PutMapping("/{id}/activar")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UsuarioResponse> activar(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.activar(id));
    }

    /**
     * Elimina un usuario.
     
     * Solo accesible por ADMIN.
     
     *
     * @param id ID del usuario.
     * @return Respuesta sin contenido.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}