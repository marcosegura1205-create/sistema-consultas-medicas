package pe.edu.utp.consultas_medicas.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Entidad que representa la historia clínica registrada durante la atención médica.
 */
@Entity
@Table(name = "historias_clinicas")
@Getter
@Setter
public class HistoriaClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Cita a la que corresponde esta historia clínica.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cita_id", nullable = false, unique = true)
    private Cita cita;

    @Column(name = "diagnostico", nullable = false, length = 2000)
    private String diagnostico;

    @Column(name = "tratamiento", length = 2000)
    private String tratamiento;

    @Column(name = "observaciones", length = 2000)
    private String observaciones;

    @Column(name = "medicamentos", length = 2000)
    private String medicamentos;

    @Column(name = "indicaciones", length = 2000)
    private String indicaciones;

    @Column(name = "presion_arterial", length = 100)
    private String presionArterial;

    @Column(name = "peso", length = 50)
    private String peso;

    @Column(name = "talla", length = 50)
    private String talla;

    @Column(name = "proximo_control", length = 255)
    private String proximoControl;

    @Column(name = "creado_en", nullable = false)
    private LocalDateTime creadoEn = LocalDateTime.now();

    @Column(name = "actualizado_en")
    private LocalDateTime actualizadoEn;

    public HistoriaClinica() {
    }
}

