package pe.edu.utp.consultas_medicas.dto.request;

import jakarta.validation.constraints.NotBlank;
import pe.edu.utp.consultas_medicas.model.entity.Paciente;

import java.time.LocalDate;

/**
 * DTO para crear o actualizar un paciente.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public class PacienteRequest {

    /**
     * DNI del paciente.
     */
    @NotBlank(message = "El DNI es obligatorio")
    private String dni;

    /**
     * Nombre del paciente.
     */
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    /**
     * Apellido del paciente.
     */
    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;

    /**
     * Fecha de nacimiento.
     */
    private LocalDate fechaNacimiento;

    /**
     * Teléfono.
     */
    private String telefono;

    /**
     * Email.
     */
    private String email;

    /**
     * Dirección.
     */
    private String direccion;

    /**
     * Género.
     */
    private Paciente.Genero genero;

    /**
     * Construye el DTO.
     */
    public PacienteRequest() {
    }

    // Getters y setters

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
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

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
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

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Paciente.Genero getGenero() {
        return genero;
    }

    public void setGenero(Paciente.Genero genero) {
        this.genero = genero;
    }
}