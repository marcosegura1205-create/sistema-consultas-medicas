package pe.edu.utp.consultas_medicas.dto.response;

import lombok.Getter;
import lombok.Setter;
import pe.edu.utp.consultas_medicas.model.entity.Cita;
import pe.edu.utp.consultas_medicas.model.entity.Pago;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class PagoResponse {

    private Long id;
    private Long citaId;

    private BigDecimal monto;
    private Pago.MedioPago medioPago;
    private String referencia;
    private Pago.EstadoPago estadoPago;

    private LocalDateTime creadoEn;
    private LocalDateTime actualizadoEn;

    private Cita.EstadoCita estadoCita;

    /**
     * Base64 para mostrar el comprobante en la UI (opcional).
     */
    private String comprobanteBase64;
}

