package pe.edu.utp.consultas_medicas.dto.response;

import java.util.List;

/**
 * DTO de respuesta para autenticación.
 
 * Contiene el token JWT y la información pública del usuario (sin devolver la contraseña).
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public class AuthResponse {

    /**
     * Token JWT generado.
     */
    private String token;

    /**
     * Username del usuario autenticado.
     */
    private String username;

    /**
     * Nombre del usuario.
     */
    private String nombre;

    /**
     * Apellido del usuario.
     */
    private String apellido;

    /**
     * Email del usuario.
     */
    private String email;

    /**
     * Rol del usuario.
     */
    private String rol;

    /**
     * Lista de roles/autoridades incluidos en el token.
     */
    private List<String> roles;

    /**
     * Constructor por defecto requerido por serialización.
     */
    public AuthResponse() {
        // Constructor vacío.
    }

    /**
     * Construye la respuesta con token y datos del usuario.
     *
     * @param token Token JWT.
     * @param username Username.
     * @param nombre Nombre.
     * @param apellido Apellido.
     * @param email Email.
     * @param rol Rol del usuario.
     * @param roles Roles/autoridades.
     */
    public AuthResponse(String token, String username, String nombre, String apellido, String email, String rol, List<String> roles) {
        this.token = token;
        this.username = username;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.rol = rol;
        this.roles = roles;
    }

    /**
     * Obtiene el token JWT.
     *
     * @return Token JWT.
     */
    public String getToken() {
        return token;
    }

    /**
     * Asigna el token JWT.
     *
     * @param token Token JWT.
     */
    public void setToken(String token) {
        this.token = token;
    }

    /**
     * Obtiene el username.
     *
     * @return Username.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Asigna el username.
     *
     * @param username Username.
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Obtiene el nombre.
     *
     * @return Nombre.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna el nombre.
     *
     * @param nombre Nombre.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el apellido.
     *
     * @return Apellido.
     */
    public String getApellido() {
        return apellido;
    }

    /**
     * Asigna el apellido.
     *
     * @param apellido Apellido.
     */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /**
     * Obtiene el email.
     *
     * @return Email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Asigna el email.
     *
     * @param email Email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Obtiene el rol.
     *
     * @return Rol.
     */
    public String getRol() {
        return rol;
    }

    /**
     * Asigna el rol.
     *
     * @param rol Rol.
     */
    public void setRol(String rol) {
        this.rol = rol;
    }

    /**
     * Obtiene los roles/autoridades.
     *
     * @return Lista de roles.
     */
    public List<String> getRoles() {
        return roles;
    }

    /**
     * Asigna los roles/autoridades.
     *
     * @param roles Lista de roles.
     */
    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}

