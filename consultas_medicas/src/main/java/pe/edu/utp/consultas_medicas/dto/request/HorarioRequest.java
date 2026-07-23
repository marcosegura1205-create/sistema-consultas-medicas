package pe.edu.utp.consultas_medicas.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalTime;

import pe.edu.utp.consultas_medicas.model.entity.HorarioMedico;

/**
 * DTO para crear un horario de médico.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public class HorarioRequest {

    /**
     * Día de la semana.
     */
    @NotNull(message = "El día es obligatorio")
    private HorarioMedico.DiaSemana diaSemana;

    /**
     * Hora de inicio.
     */
    @NotNull(message = "La hora de inicio es obligatoria")
    private LocalTime horaInicio;

    /**
     * Hora de fin.
     */
    @NotNull(message = "La hora de fin es obligatoria")
    private LocalTime horaFin;

    /**
     * Si está activo.
     */
    private Boolean activo = true;

    /**
     * Construye el DTO.
     */
    public HorarioRequest() {
    }

    // Getters y setters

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