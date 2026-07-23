package pe.edu.utp.consultas_medicas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.utp.consultas_medicas.model.entity.HorarioMedico;

import java.util.List;

/**
 * Repositorio para acceder a los horarios de los médicos.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Repository
public interface HorarioMedicoRepository extends JpaRepository<HorarioMedico, Long> {

    /**
     * Lista horarios de un médico activo.
     *
     * @param medicoId ID del médico.
     * @return Lista de horarios.
     */
    @Query("SELECT h FROM HorarioMedico h WHERE h.medico.id = :medicoId AND h.activo = true")
    List<HorarioMedico> findByMedicoIdAndActivoTrue(@Param("medicoId") Long medicoId);

    /**
     * Lista todos los horarios de un médico.
     *
     * @param medicoId ID del médico.
     * @return Lista de horarios.
     */
    List<HorarioMedico> findByMedicoId(Long medicoId);
}