package pe.edu.utp.consultas_medicas.dto.request;

import lombok.Getter;
import lombok.Setter;
import pe.edu.utp.consultas_medicas.model.entity.Pago;

@Getter
@Setter
public class CambioEstadoPagoRequest {
    private Pago.EstadoPago estadoPago;
}

