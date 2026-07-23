package pe.edu.utp.consultas_medicas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.utp.consultas_medicas.model.entity.Paciente;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para acceder a los datos de los pacientes.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    /**
     * Busca un paciente por DNI.
     *
     * @param dni DNI del paciente.
     * @return Optional con el paciente.
     */
    Optional<Paciente> findByDni(String dni);

    /**
     * Busca pacientes por nombre o apellido.
     *
     * @param term Término de búsqueda.
     * @return Lista de pacientes.
     */
    @Query("SELECT p FROM Paciente p WHERE LOWER(p.nombre) LIKE LOWER(CONCAT('%', :term, '%')) OR LOWER(p.apellido) LIKE LOWER(CONCAT('%', :term, '%'))")
    List<Paciente> searchByTerm(@Param("term") String term);

    /**
     * Busca pacientes por DNI.
     *
     * @param dni DNI del paciente.
     * @return Lista de pacientes.
     */
    List<Paciente> findByDniContaining(String dni);
}