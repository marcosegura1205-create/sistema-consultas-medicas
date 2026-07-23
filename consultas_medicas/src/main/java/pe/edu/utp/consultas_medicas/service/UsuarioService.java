package pe.edu.utp.consultas_medicas.service;

import pe.edu.utp.consultas_medicas.dto.request.UsuarioRequest;
import pe.edu.utp.consultas_medicas.dto.response.AuthResponse;
import pe.edu.utp.consultas_medicas.dto.response.UsuarioResponse;

import java.util.List;

/**
 * Servicio de usuarios.
 
 * Define operaciones relacionadas con autenticación y manejo de usuarios.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public interface UsuarioService {

    /**
     * Valida credenciales del usuario y genera una respuesta de autenticación.
     *
     * @param username Username.
     * @param password Contraseña en texto plano.
     * @return {@link AuthResponse} con token JWT y datos del usuario.
     */
    AuthResponse login(String username, String password);

    /**
     * Lista todos los usuarios.
     *
     * @return Lista de usuarios.
     */
    List<UsuarioResponse> listarTodos();

    /**
     * Busca un usuario por ID.
     *
     * @param id ID del usuario.
     * @return Datos del usuario.
     */
    UsuarioResponse buscarPorId(Long id);

    /**
     * Crea un nuevo usuario.
     *
     * @param request Datos del usuario.
     * @return Usuario creado.
     */
    UsuarioResponse crear(UsuarioRequest request);

    /**
     * Actualiza un usuario existente.
     *
     * @param id      ID del usuario.
     * @param request Nuevos datos.
     * @return Usuario actualizado.
     */
    UsuarioResponse actualizar(Long id, UsuarioRequest request);

    /**
     * Cambia la contraseña de un usuario.
     *
     * @param id          ID del usuario.
     * @param password   Nueva contraseña.
     * @return Usuario actualizado.
     */
   UsuarioResponse cambiarPassword(Long id, String password);

    /**
     * Desactiva un usuario.
     *
     * @param id ID del usuario.
     * @return Usuario desactivado.
     */
    UsuarioResponse desactivar(Long id);

    /**
     * Activa un usuario.
     *
     * @param id ID del usuario.
     * @return Usuario activado.
     */
    UsuarioResponse activar(Long id);

    /**
     * Elimina un usuario.
     *
     * @param id ID del usuario.
     */
    void eliminar(Long id);
}

