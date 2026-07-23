package pe.edu.utp.consultas_medicas.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO de solicitud para el proceso de login.
 
 * Contiene las credenciales mínimas requeridas: username y password.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public class LoginRequest {

    /**
     * Username del usuario.
     */
    @NotBlank(message = "El username es obligatorio")
    private String username;

    /**
     * Contraseña del usuario.
     */
    @NotBlank(message = "La contraseña es obligatoria")
    private String password;

    /**
     * Constructor por defecto requerido por serialización.
     */
    public LoginRequest() {
        // Constructor vacío.
    }

    /**
     * Construye el DTO con username y password.
     *
     * @param username Username.
     * @param password Contraseña.
     */
    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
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
     * Obtiene la contraseña.
     *
     * @return Contraseña.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Asigna la contraseña.
     *
     * @param password Contraseña.
     */
    public void setPassword(String password) {
        this.password = password;
    }
}

