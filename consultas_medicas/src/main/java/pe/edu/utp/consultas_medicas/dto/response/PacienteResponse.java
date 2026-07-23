package pe.edu.utp.consultas_medicas.dto.response;

import pe.edu.utp.consultas_medicas.model.entity.Paciente;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO para responder datos de un paciente.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public class PacienteResponse {

    /**
     * ID del paciente.
     */
    private Long id;

    /**
     * DNI.
     */
    private String dni;

    /**
     * Nombre.
     */
    private String nombre;

    /**
     * Apellido.
     */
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
     * Fecha de creación.
     */
    private LocalDateTime creadoEn;

    /**
     * Construye el DTO.
     */
    public PacienteResponse() {
    }

    // Getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getCreadoEn() {
        return creadoEn;
    }

    public void setCreadoEn(LocalDateTime creadoEn) {
        this.creadoEn = creadoEn;
    }
}