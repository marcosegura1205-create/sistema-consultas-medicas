package pe.edu.utp.consultas_medicas.dto.response;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO para responder datos de un médico.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public class MedicoResponse {

    /**
     * ID del médico.
     */
    private Long id;

    /**
     * Nombre del médico.
     */
    private String nombre;

    /**
     * Apellido del médico.
     */
    private String apellido;

    /**
     * Especialidad.
     */
    private String especialidad;

    /**
     * Colegiatura.
     */
    private String colegiatura;

    /**
     * Teléfono.
     */
    private String telefono;

    /**
     * Email.
     */
    private String email;

    /**
     * Si está activo.
     */
    private Boolean activo;

    /**
     * Lista de horarios.
     */
    private List<HorarioResponse> horarios;

    /**
     * Fecha de creación.
     */
    private LocalDateTime creadoEn;

    /**
     * Construye el DTO.
     */
    public MedicoResponse() {
    }

    // Getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getColegiatura() {
        return colegiatura;
    }

    public void setColegiatura(String colegiatura) {
        this.colegiatura = colegiatura;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public List<HorarioResponse> getHorarios() {
        return horarios;
    }

    public void setHorarios(List<HorarioResponse> horarios) {
        this.horarios = horarios;
    }

    public LocalDateTime getCreadoEn() {
        return creadoEn;
    }

    public void setCreadoEn(LocalDateTime creadoEn) {
        this.creadoEn = creadoEn;
    }
}