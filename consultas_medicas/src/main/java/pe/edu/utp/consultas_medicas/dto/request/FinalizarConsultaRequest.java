package pe.edu.utp.consultas_medicas.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

/**
 * Request para finalizar una consulta y guardar historia clínica.
 */
@Getter
@Setter
public class FinalizarConsultaRequest {

    @NotBlank(message = "El diagnóstico es obligatorio")
    private String diagnostico;

    private String tratamiento;

    private String observaciones;

    private String medicamentos;

    private String indicaciones;

    private String presionArterial;

    private String peso;

    private String talla;

    private String proximoControl;
}

