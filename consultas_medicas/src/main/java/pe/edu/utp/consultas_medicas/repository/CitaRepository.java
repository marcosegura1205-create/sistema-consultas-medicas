package pe.edu.utp.consultas_medicas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.utp.consultas_medicas.model.entity.Cita;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio para acceder a los datos de las citas médicas.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {

    /**
     * Busca una cita que conflictúe con el horario del médico.
     
     * Verifica si existe una cita activa (no cancelada) para el mismo médico,
     * fecha y hora.
     
     *
     * @param medicoId ID del médico.
     * @param fecha    Fecha de la cita.
     * @param hora    Hora de la cita.
     * @return Optional con la cita conflictiva.
     */
    @Query("SELECT c FROM Cita c WHERE c.medico.id = :medicoId AND c.fecha = :fecha AND c.hora = :hora AND c.estado != 'CANCELADA'")
    Optional<Cita> findCitaConflicto(
            @Param("medicoId") Long medicoId,
            @Param("fecha") LocalDate fecha,
            @Param("hora") LocalTime hora
    );

    List<Cita> findByMedicoIdOrderByFechaAscHoraAsc(Long medicoId);

    /**
     * Lista las citas del día que no están canceladas.
     *
     * @param fecha Fecha de búsqueda.
     * @return Lista de citas.
     */
    @Query("SELECT c FROM Cita c WHERE c.fecha = :fecha AND c.estado != 'CANCELADA' ORDER BY c.hora")
    List<Cita> findCitasDeHoy(@Param("fecha") LocalDate fecha);

    /**
     * Cuenta las citas activas de un médico.
     *
     * @param medicoId ID del médico.
     * @return Cantidad de citas.
     */
    @Query("SELECT COUNT(c) FROM Cita c WHERE c.medico.id = :medicoId AND c.estado != 'CANCELADA'")
    Long countCitasPorMedico(@Param("medicoId") Long medicoId);

    /**
     * Lista el historial de citas de un paciente.
     *
     * @param pacienteId ID del paciente.
     * @return Lista de citas ordenadas por fecha/hora descendente.
     */
    @Query("SELECT c FROM Cita c WHERE c.paciente.id = :pacienteId ORDER BY c.fecha DESC, c.hora DESC")
    List<Cita> findHistorialPaciente(@Param("pacienteId") Long pacienteId);

    /**
     * Lista las citas de un médico por fecha.
     *
     * @param medicoId ID del médico.
     * @param fecha   Fecha de búsqueda.
     * @return Lista de citas.
     */
    @Query("SELECT c FROM Cita c WHERE c.medico.id = :medicoId AND c.fecha = :fecha AND c.estado != 'CANCELADA' ORDER BY c.hora")
    List<Cita> findByMedicoAndFecha(
            @Param("medicoId") Long medicoId,
            @Param("fecha") LocalDate fecha
    );

    /**
     * Lista las citas entre fechas.
     *
     * @param fechaInicio Fecha inicial.
     * @param fechaFin   Fecha final.
     * @return Lista de citas.
     */
    @Query("SELECT c FROM Cita c WHERE c.fecha BETWEEN :fechaInicio AND :fechaFin AND c.estado != 'CANCELADA' ORDER BY c.fecha, c.hora")
    List<Cita> findCitasPorFechas(
            @Param("fechaInicio") LocalDate fechaInicio,
            @Param("fechaFin") LocalDate fechaFin
    );

    /**
     * Cuenta médicos más solicitados.
     *
     * @return Lista de resultados con ID y cantidad.
     */
    @Query("SELECT c.medico.id, COUNT(c) FROM Cita c WHERE c.estado != 'CANCELADA' GROUP BY c.medico.id ORDER BY COUNT(c) DESC")
    List<Object[]> findMedicosMasSolicitados();
}