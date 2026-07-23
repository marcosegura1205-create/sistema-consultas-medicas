package pe.edu.utp.consultas_medicas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.utp.consultas_medicas.model.entity.Usuario;

import java.util.Optional;

/**
 * Repositorio para acceder a los datos de usuarios.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Encuentra un usuario por username.
     *
     * @param username Username del usuario.
     * @return Usuario si existe.
     */
    Optional<Usuario> findByUsername(String username);

    /**
     * Verifica si existe un usuario con el username indicado.
     *
     * @param username Username a verificar.
     * @return {@code true} si existe.
     */
    boolean existsByUsername(String username);

    /**
     * Verifica si existe un usuario con el email indicado.
     *
     * @param email Email a verificar.
     * @return {@code true} si existe.
     */
    boolean existsByEmail(String email);
}

