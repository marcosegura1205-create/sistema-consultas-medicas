package pe.edu.utp.consultas_medicas.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO para crear o actualizar un médico.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public class MedicoRequest {

    /**
     * Nombre del médico.
     */
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    /**
     * Apellido del médico.
     */
    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;

    /**
     * Especialidad del médico.
     */
    @NotBlank(message = "La especialidad es obligatoria")
    private String especialidad;

    /**
     * Número de colegiatura.
     */
    private String colegiatura;

    /**
     * Teléfono de contacto.
     */
    private String telefono;

    /**
     * Email.
     */
    private String email;

    /**
     * Construye el DTO.
     */
    public MedicoRequest() {
    }

    // Getters y setters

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
}