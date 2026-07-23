package pe.edu.utp.consultas_medicas.dto.response;

import pe.edu.utp.consultas_medicas.model.entity.Cita;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * DTO para responder datos de una cita médica.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public class CitaResponse {

    /**
     * ID de la cita.
     */
    private Long id;

    /**
     * Datos del paciente.
     */
    private PacienteResponse paciente;

    /**
     * Datos del médico.
     */
    private MedicoResponse medico;

    /**
     * Fecha de la cita.
     */
    private LocalDate fecha;

    /**
     * Hora de la cita.
     */
    private LocalTime hora;

    /**
     * Estado de la cita.
     */
    private Cita.EstadoCita estado;

    /**
     * Motivo de la consulta.
     */
    private String motivo;

    /**
     * Motivo de rechazo (si la cita fue RECHAZADA).
     */
    private String motivoRechazo;


    /**
     * Observaciones.
     */
    private String observaciones;

    /**
     * Usuario que creó la cita.
     */
    private String creadoPor;

    /**
     * Fecha de creación.
     */
    private LocalDateTime creadoEn;

    /**
     * Fecha de última actualización.
     */
    private LocalDateTime actualizadoEn;

    /**
     * Construye el DTO.
     */
    public CitaResponse() {
    }

    // Getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PacienteResponse getPaciente() {
        return paciente;
    }

    public void setPaciente(PacienteResponse paciente) {
        this.paciente = paciente;
    }

    public MedicoResponse getMedico() {
        return medico;
    }

    public void setMedico(MedicoResponse medico) {
        this.medico = medico;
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

    public Cita.EstadoCita getEstado() {
        return estado;
    }

    public void setEstado(Cita.EstadoCita estado) {
        this.estado = estado;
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

    public String getMotivoRechazo() {
        return motivoRechazo;
    }

    public void setMotivoRechazo(String motivoRechazo) {
        this.motivoRechazo = motivoRechazo;
    }

    public String getCreadoPor() {
        return creadoPor;
    }


    public void setCreadoPor(String creadoPor) {
        this.creadoPor = creadoPor;
    }

    public LocalDateTime getCreadoEn() {
        return creadoEn;
    }

    public void setCreadoEn(LocalDateTime creadoEn) {
        this.creadoEn = creadoEn;
    }

    public LocalDateTime getActualizadoEn() {
        return actualizadoEn;
    }

    public void setActualizadoEn(LocalDateTime actualizadoEn) {
        this.actualizadoEn = actualizadoEn;
    }
}