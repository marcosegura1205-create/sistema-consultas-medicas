package pe.edu.utp.consultas_medicas.service;

import pe.edu.utp.consultas_medicas.dto.request.PacienteRequest;
import pe.edu.utp.consultas_medicas.dto.response.PacienteResponse;

import java.util.List;

/**
 * Interfaz del servicio de pacientes.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public interface PacienteService {

    /**
     * Lista todos los pacientes.
     *
     * @return Lista de pacientes.
     */
    List<PacienteResponse> listarTodos();

    /**
     * Busca un paciente por ID.
     *
     * @param id ID del paciente.
     * @return Datos del paciente.
     */
    PacienteResponse buscarPorId(Long id);

    /**
     * Crea un nuevo paciente.
     *
     * @param request Datos del paciente.
     * @return Paciente creado.
     */
    PacienteResponse crear(PacienteRequest request);

    /**
     * Actualiza un paciente existente.
     *
     * @param id      ID del paciente.
     * @param request Nuevos datos.
     * @return Paciente actualizado.
     */
    PacienteResponse actualizar(Long id, PacienteRequest request);

    /**
     * Elimina un paciente.
     *
     * @param id ID del paciente.
     */
    void eliminar(Long id);

    /**
     * Busca pacientes por término.
     *
     * @param q Término de búsqueda.
     * @return Lista de pacientes.
     */
    List<PacienteResponse> buscar(String q);
}