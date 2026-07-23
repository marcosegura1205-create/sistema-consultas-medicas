package pe.edu.utp.consultas_medicas.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Entidad JPA que representa una cita médica.
 
 * Una cita relaciona un paciente con un médico en una fecha y hora específicas.
 * El estado de la cita indica su progreso: PROGRAMADA, CONFIRMADA, CANCELADA,
 * COMPLETADA o REPROGRAMADA.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Entity
@Table(name = "citas")
@Getter
@Setter
public class Cita {

    /**
     * Identificador único de la cita.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Paciente asociado a la cita.
     
     * Relación muchos a uno con {@link Paciente}. Obligatorio.
     
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;

    /**
     * Médico asociado a la cita.
     
     * Relación muchos a uno con {@link Medico}. Obligatorio.
     
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medico_id", nullable = false)
    private Medico medico;

    /**
     * Fecha de la cita.
     */
    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    /**
     * Hora de la cita.
     */
    @Column(name = "hora", nullable = false)
    private LocalTime hora;

    /**
     * Estado actual de la cita.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoCita estado = EstadoCita.PROGRAMADA;

    /**
     * Motivo de la consulta.
     */
    @Column(name = "motivo")
    private String motivo;

    /**
     * Motivo de rechazo (cuando la cita es RECHAZADA).
     */
    @Column(name = "motivo_rechazo")
    private String motivoRechazo;


    /**
     * Observaciones adicionales.
     */
    @Column(name = "observaciones")
    private String observaciones;

    /**
     * Usuario que creó la cita.
     
     * Relación muchos a uno con {@link Usuario}.
     
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creado_por")
    private Usuario creadoPor;

    /**
     * Fecha de creación de la cita.
     */
    @Column(name = "creadoEn", nullable = false)
    private LocalDateTime creadoEn = LocalDateTime.now();

    /**
     * Fecha de última actualización.
     */
    @Column(name = "actualizadoEn")
    private LocalDateTime actualizadoEn;

    /**
     * Construye la entidad.
     */
    public Cita() {
        // Constructor requerido por JPA.
    }

    /**
     * Estado de la cita médica.
     */
    public enum EstadoCita {
        /**
         * Cita agendada, pendiente de confirmación.
         */
        PROGRAMADA,

        /**
         * Cita confirmada por el paciente o médico.
         */
        CONFIRMADA,

        /**
         * Cita rechazada por el paciente o médico.
         */
        RECHAZADA,

        /**
         * Cita en consulta (inicio de atención médica).
         */
        EN_CONSULTA,

        /**
         * Cita finalizada (atención médica culminada).
         */
        FINALIZADA,

        /**
         * Cita cancelada por el paciente o médico.
         */
        CANCELADA,

        /**
         * Cita completada (ya atendida).
         *
         * @deprecated Usar {@link #FINALIZADA}.
         */
        COMPLETADA,

        /**
         * Cita reprogramada a otra fecha/hora.
         */
        REPROGRAMADA
    }
}
