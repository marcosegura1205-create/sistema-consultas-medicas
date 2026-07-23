package pe.edu.utp.consultas_medicas.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import pe.edu.utp.consultas_medicas.model.entity.Pago;

import java.math.BigDecimal;

/**
 * Request para registrar un pago.
 */
@Getter
@Setter
public class PagoRequest {

    @NotNull
    private Long citaId;

    @NotNull
    private BigDecimal monto;

    @NotNull
    private Pago.MedioPago medioPago;

    private String referencia;

    /**
     * Base64 del comprobante. Se llena desde multipart en el controller.
     */
    private String comprobanteBase64;
}


