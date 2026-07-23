package pe.edu.utp.consultas_medicas.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * DTO para crear o actualizar una cita médica.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public class CitaRequest {

    /**
     * ID del paciente.
     */
    @NotNull(message = "El paciente es obligatorio")
    private Long pacienteId;

    /**
     * ID del médico.
     */
    @NotNull(message = "El médico es obligatorio")
    private Long medicoId;

    /**
     * Fecha de la cita.
     */
    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    /**
     * Hora de la cita.
     */
    @NotNull(message = "La hora es obligatoria")
    private LocalTime hora;

    /**
     * Motivo de la consulta.
     */
    private String motivo;

    /**
     * Observaciones.
     */
    private String observaciones;

    /**
     * Construye el DTO.
     */
    public CitaRequest() {
    }

    // Getters y setters

    public Long getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(Long pacienteId) {
        this.pacienteId = pacienteId;
    }

    public Long getMedicoId() {
        return medicoId;
    }

    public void setMedicoId(Long medicoId) {
        this.medicoId = medicoId;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}