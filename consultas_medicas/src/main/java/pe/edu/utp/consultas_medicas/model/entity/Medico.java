package pe.edu.utp.consultas_medicas.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA que representa a un médico del sistema.
 
 * Un médico tiene horarios de atención definidos por día de semana.
 * Puede atender múltiples pacientes a través de las citas.
 * Opcionalmente está vinculado a un {@link Usuario} para permitir login.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Entity
@Table(name = "medicos")
@Getter
@Setter
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "apellido", nullable = false)
    private String apellido;

    @Column(name = "especialidad", nullable = false)
    private String especialidad;

    @Column(name = "colegiatura", unique = true)
    private String colegiatura;

    @Column(name = "telefono")
    private String telefono;

    @Column(name = "email")
    private String email;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true;

    @OneToMany(mappedBy = "medico", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HorarioMedico> horarios = new ArrayList<>();

    /**
     * Usuario del sistema vinculado a este médico, usado para autenticación
     * y para resolver "mis citas" a partir del username logueado.
     
     * Puede ser nulo si el médico aún no tiene cuenta de acceso creada.
     
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", unique = true)
    private Usuario usuario;

    @Column(name = "creadoEn", nullable = false)
    private LocalDateTime creadoEn = LocalDateTime.now();

    public Medico() {
        // Constructor requerido por JPA.
    }

    public void addHorario(HorarioMedico horario) {
        horarios.add(horario);
        horario.setMedico(this);
    }

    public void removeHorario(HorarioMedico horario) {
        horarios.remove(horario);
        horario.setMedico(null);
    }
}