package pe.edu.utp.consultas_medicas.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import pe.edu.utp.consultas_medicas.model.entity.Cita;

@Getter
@Setter
public class CambioEstadoCitaDoctorRequest {

    @NotNull
    private Cita.EstadoCita estado;

    /**
     * Motivo requerido cuando se rechaza.
     */
    private String motivoRechazo;
}

