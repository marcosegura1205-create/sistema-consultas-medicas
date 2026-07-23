package pe.edu.utp.consultas_medicas.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class HistoriaClinicaResponse {

    private Long id;
    private Long citaId;

    private String diagnostico;
    private String tratamiento;
    private String observaciones;
    private String medicamentos;
    private String indicaciones;

    private String presionArterial;
    private String peso;
    private String talla;
    private String proximoControl;

    private LocalDateTime creadoEn;
    private LocalDateTime actualizadoEn;
}

