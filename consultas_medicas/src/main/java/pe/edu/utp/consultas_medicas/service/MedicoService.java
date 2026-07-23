package pe.edu.utp.consultas_medicas.service;

import pe.edu.utp.consultas_medicas.dto.request.MedicoRequest;
import pe.edu.utp.consultas_medicas.dto.request.HorarioRequest;
import pe.edu.utp.consultas_medicas.dto.response.MedicoResponse;
import pe.edu.utp.consultas_medicas.dto.response.HorarioResponse;

import java.util.List;

/**
 * Interfaz del servicio de médicos.
 
 * Define los métodos para gestionar médicos y sus horarios.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public interface MedicoService {

    /**
     * Lista todos los médicos activos.
     *
     * @return Lista de médicos.
     */
    List<MedicoResponse> listarTodos();

    List<MedicoResponse> listarActivos();

    /**
     * Busca un médico por ID.
     *
     * @param id ID del médico.
     * @return Datos del médico.
     */
    MedicoResponse buscarPorId(Long id);

    /**
     * Crea un nuevo médico.
     *
     * @param request Datos del médico.
     * @return Médico creado.
     */
    MedicoResponse crear(MedicoRequest request);

    /**
     * Actualiza un médico existente.
     *
     * @param id      ID del médico.
     * @param request Nuevos datos.
     * @return Médico actualizado.
     */
    MedicoResponse actualizar(Long id, MedicoRequest request);

    /**
     * Elimina un médico.
     *
     * @param id ID del médico.
     */
    void eliminar(Long id);

    /**
     * Lista los horarios de un médico.
     *
     * @param medicoId ID del médico.
     * @return Lista de horarios.
     */
    List<HorarioResponse> listarHorarios(Long medicoId);

    /**
     * Agrega un horario a un médico.
     *
     * @param medicoId    ID del médico.
     * @param request Datos del horario.
     * @return Horario creado.
     */
    HorarioResponse agregarHorario(Long medicoId, HorarioRequest request);

    /**
     * Elimina un horario.
     *
     * @param medicoId  ID del médico.
     * @param horarioId ID del horario.
     */
    void eliminarHorario(Long medicoId, Long horarioId);
}