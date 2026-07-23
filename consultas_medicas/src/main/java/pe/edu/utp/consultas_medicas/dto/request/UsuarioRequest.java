package pe.edu.utp.consultas_medicas.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import pe.edu.utp.consultas_medicas.model.entity.Rol;

/**
 * DTO para crear o actualizar un usuario.
 
 * Se utiliza en las peticiones POST y PUT del endpoint de usuarios.
 * La contraseña solo se incluye al crear; para actualizar se usa otro DTO.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public class UsuarioRequest {

    /**
     * Username del usuario.
     */
    @NotBlank(message = "El username es obligatorio")
    private String username;

    /**
     * Password del usuario.
     */
    private String password;

    /**
     * Nombre del usuario.
     */
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    /**
     * Apellido del usuario.
     */
    private String apellido;

    /**
     * Email del usuario.
     */
    @Email(message = "El email debe ser válido")
    private String email;

    /**
     * Rol asignado al usuario.
     */
    @NotNull(message = "El rol es obligatorio")
    private Rol rol;

    /**
     * Estado activo/inactivo del usuario. Nulo al crear (siempre se crea activo).
     */
    private Boolean activo;

    /**
     * Construye el DTO.
     */
    public UsuarioRequest() {
    }

    // Getters y setters

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}