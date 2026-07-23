package pe.edu.utp.consultas_medicas.dto.request;

import lombok.Getter;
import lombok.Setter;
import pe.edu.utp.consultas_medicas.model.entity.Cita;

@Getter
@Setter
public class CambioEstadoCitaRequest {
    /**
     * Recibimos el estado como String para evitar errores de mapeo/deserialización
     * y para poder normalizar valores (por ejemplo COMPLETADA -> FINALIZADA).
     */
    private String estado;
}


