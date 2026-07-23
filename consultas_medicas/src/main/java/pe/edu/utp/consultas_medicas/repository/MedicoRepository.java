package pe.edu.utp.consultas_medicas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.utp.consultas_medicas.model.entity.Medico;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para acceder a los datos de los médicos.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {

    /**
     * Busca un médico por colegiatura.
     *
     * @param colegiatura Número de colegiatura.
     * @return Optional con el médico.
     */
    Optional<Medico> findByColegiatura(String colegiatura);

        Optional<Medico> findByUsuarioUsername(String username);


    /**
     * Lista médicos activos.
     *
     * @return Lista de médicos activos.
     */
    List<Medico> findByActivoTrue();

Optional<Medico> findByEmail(String email);}