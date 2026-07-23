package pe.edu.utp.consultas_medicas.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

/**
 * Entidad JPA que representa el horario de atención de un médico.
 
 * Define las horas de inicio y fin de atención por cada día de la semana.
 * Un médico puede tener múltiples horarios (mañana/tarde) por día.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Entity
@Table(name = "horarios_medico")
@Getter
@Setter
public class HorarioMedico {

    /**
     * Identificador único del horario.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Médico asociado a este horario.
     
     * Relación muchos a uno con {@link Medico}.
     
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medico_id", nullable = false)
    private Medico medico;

    /**
     * Día de la semana.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "dia_semana", nullable = false)
    private DiaSemana diaSemana;

    /**
     * Hora de inicio de atención.
     */
    @Column(name = "hora_inicio", nullable = false)
    private LocalTime horaInicio;

    /**
     * Hora de fin de atención.
     */
    @Column(name = "hora_fin", nullable = false)
    private LocalTime horaFin;

    /**
     * Indica si el horario está activo.
     */
    @Column(name = "activo", nullable = false)
    private Boolean activo = true;

    /**
     * Construye la entidad.
     */
    public HorarioMedico() {
        // Constructor requerido por JPA.
    }

    /**
     * Día de la semana para los horarios.
     */
    public enum DiaSemana {
        /**
         * Lunes.
         */
        LUNES,
        /**
         * Martes.
         */
        MARTES,
        /**
         * Miércoles.
         */
        MIERCOLES,
        /**
         * Jueves.
         */
        JUEVES,
        /**
         * Viernes.
         */
        VIERNES,
        /**
         * Sábado.
         */
        SABADO
    }
}