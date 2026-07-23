package pe.edu.utp.consultas_medicas.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad JPA que representa a un paciente del sistema.
 
 * Un paciente puede tener múltiples citas médicas programadas.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Entity
@Table(name = "pacientes")
@Getter
@Setter
public class Paciente {

    /**
     * Identificador único del paciente.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * DNI del paciente (único, no nulo).
     */
    @Column(name = "dni", nullable = false, unique = true)
    private String dni;

    /**
     * Nombre del paciente.
     */
    @Column(name = "nombre", nullable = false)
    private String nombre;

    /**
     * Apellido del paciente.
     */
    @Column(name = "apellido", nullable = false)
    private String apellido;

    /**
     * Fecha de nacimiento del paciente.
     */
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    /**
     * Teléfono de contacto del paciente.
     */
    @Column(name = "telefono")
    private String telefono;

    /**
     * Email del paciente.
     */
    @Column(name = "email")
    private String email;

    /**
     * Dirección del paciente.
     */
    @Column(name = "direccion")
    private String direccion;

    /**
     * Género del paciente.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "genero")
    private Genero genero;

    /**
     * Fecha de creación del registro.
     */
    @Column(name = "creadoEn", nullable = false)
    private LocalDateTime creadoEn = LocalDateTime.now();

    /**
     * Construye la entidad.
     */
    public Paciente() {
        // Constructor requerido por JPA.
    }

    /**
     * Género del paciente.
     */
    public enum Genero {
        /**
         * Masculino.
         */
        MASCULINO,
        /**
         * Femenino.
         */
        FEMENINO,
        /**
         * Otro.
         */
        OTRO
    }
}