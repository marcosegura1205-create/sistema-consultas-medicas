package pe.edu.utp.consultas_medicas.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

/**
 * Entidad JPA que representa a un usuario del sistema.
 
 * Los usuarios se autentican usando JWT y tienen contraseñas almacenadas con BCrypt.
 * El rol define los permisos a través de Spring Security.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Entity
@Table(name = "usuarios")
@Getter
@Setter
public class Usuario implements UserDetails {

    /**
     * Identificador único del usuario.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Username del usuario (único, no nulo).
     */
    @Column(name = "username", nullable = false, unique = true)
    private String username;

    /**
     * Password del usuario (almacenado encriptado con BCrypt).
     */
    @Column(name = "password", nullable = false)
    private String password;

    /**
     * Nombre del usuario.
     */
    @Column(name = "nombre")
    private String nombre;

    /**
     * Apellido del usuario.
     */
    @Column(name = "apellido")
    private String apellido;

    /**
     * Email del usuario (único).
     */
    @Column(name = "email", unique = true)
    private String email;

    /**
     * Rol asignado al usuario.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "rol", nullable = false)
    private Rol rol;

    /**
     * Indica si el usuario está activo.
     */
    @Column(name = "activo", nullable = false)
    private Boolean activo = true;

    /**
     * Fecha de creación.
     */
    @Column(name = "creadoEn", nullable = false)
    private LocalDateTime creadoEn = LocalDateTime.now();

    /**
     * Construye la entidad.
     */
    public Usuario() {
        // Constructor requerido por JPA.
    }

    /**
     * Obtiene las autoridades (roles) para Spring Security.
     
     * Se mappea el rol del dominio a la autoridad con el prefijo requerido por Spring.
     * Ejemplo: {@code Rol.ADMIN} => {@code ROLE_ADMIN}.
     
     *
     * @return Lista de autoridades.
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (rol == null) {
            return List.of();
        }
        String authority = switch (rol) {
            case ADMIN -> "ROLE_ADMIN";
            case RECEPCIONISTA -> "ROLE_RECEPCIONISTA";
            case MEDICO -> "ROLE_MEDICO";
        };

        return List.of(new SimpleGrantedAuthority(authority));
    }

    /**
     * Indica si el usuario está activo.
     *
     * @return {@code true} si está activo.
     */
    @Override
    public boolean isEnabled() {
        return Boolean.TRUE.equals(activo);
    }

    /**
     * Indica si la cuenta está vencida.
     *
     * @return Siempre {@code true}.
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * Indica si la cuenta no está bloqueada.
     *
     * @return Siempre {@code true}.
     */
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * Indica si el password está vigente.
     *
     * @return Siempre {@code true}.
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }
}

