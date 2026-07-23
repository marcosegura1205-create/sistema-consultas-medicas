package pe.edu.utp.consultas_medicas.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad JPA que representa un pago asociado a una cita.
 */
@Entity
@Table(name = "pagos")
@Getter
@Setter
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cita_id", nullable = false)
    private Cita cita;

    @Column(name = "monto", nullable = false, precision = 10, scale = 2)
    private BigDecimal monto;

    @Enumerated(EnumType.STRING)
    @Column(name = "medio_pago", nullable = false)
    private MedioPago medioPago;

    @Column(name = "referencia")
    private String referencia;

    /**
     * Se guarda el comprobante (subido desde la UI) como Base64.
     * NOTA: en un sistema real suele ir a un storage (S3, etc.).
     */
    @Lob
    @Column(name = "comprobante_base64")
    private String comprobanteBase64;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_pago", nullable = false)
    private EstadoPago estadoPago = EstadoPago.PENDIENTE;

    @Column(name = "creadoEn", nullable = false)
    private LocalDateTime creadoEn = LocalDateTime.now();

    @Column(name = "actualizadoEn")
    private LocalDateTime actualizadoEn;

    public enum MedioPago {
        YAPE,
        PLIN,
        TARJETA
    }

    public enum EstadoPago {
        PENDIENTE,
        PAGADO,
        RECHAZADO
    }
}

