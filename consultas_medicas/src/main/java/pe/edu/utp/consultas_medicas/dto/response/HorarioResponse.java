package pe.edu.utp.consultas_medicas.dto.response;

import pe.edu.utp.consultas_medicas.model.entity.HorarioMedico;

import java.time.LocalTime;

/**
 * DTO para responder datos de un horario de médico.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public class HorarioResponse {

    /**
     * ID del horario.
     */
    private Long id;

    /**
     * ID del médico.
     */
    private Long medicoId;

    /**
     * Día de la semana.
     */
    private HorarioMedico.DiaSemana diaSemana;

    /**
     * Hora de inicio.
     */
    private LocalTime horaInicio;

    /**
     * Hora de fin.
     */
    private LocalTime horaFin;

    /**
     * Si está activo.
     */
    private Boolean activo;

    /**
     * Construye el DTO.
     */
    public HorarioResponse() {
    }

    // Getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMedicoId() {
        return medicoId;
    }

    public void setMedicoId(Long medicoId) {
        this.medicoId = medicoId;
    }

    public HorarioMedico.DiaSemana getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(HorarioMedico.DiaSemana diaSemana) {
        this.diaSemana = diaSemana;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}