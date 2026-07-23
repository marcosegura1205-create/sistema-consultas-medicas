package pe.edu.utp.consultas_medicas.dto.response;

import pe.edu.utp.consultas_medicas.model.entity.Rol;

import java.time.LocalDateTime;

/**
 * DTO para responder datos de un usuario.
 
 * No incluye la contraseña por seguridad.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public class UsuarioResponse {

    /**
     * ID del usuario.
     */
    private Long id;

    /**
     * Username del usuario.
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
    private Rol rol;

    /**
     * Si el usuario está activo.
     */
    private Boolean activo;

    /**
     * Fecha de creación.
     */
    private LocalDateTime creadoEn;

    /**
     * Construye el DTO.
     */
    public UsuarioResponse() {
    }

    // Getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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

    public LocalDateTime getCreadoEn() {
        return creadoEn;
    }

    public void setCreadoEn(LocalDateTime creadoEn) {
        this.creadoEn = creadoEn;
    }
}