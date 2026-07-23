package pe.edu.utp.consultas_medicas.service;

import pe.edu.utp.consultas_medicas.dto.request.CitaRequest;
import pe.edu.utp.consultas_medicas.dto.response.CitaResponse;

import java.time.LocalDate;
import java.util.List;

/**
 * Interfaz del servicio de citas médicas.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
public interface CitaService {

    List<CitaResponse> listarTodos();

    CitaResponse buscarPorId(Long id);

    CitaResponse crear(CitaRequest request, String username);

    CitaResponse actualizar(Long id, CitaRequest request);

    CitaResponse cancelar(Long id);

    CitaResponse reprogramar(Long id, CitaRequest request);

    CitaResponse confirmar(Long id);

    CitaResponse cambiarEstado(Long id, String estado);

    CitaResponse cancelarCita(Long id);

    void eliminar(Long id);

    List<CitaResponse> listarCitasDeHoy(LocalDate fecha);

    List<CitaResponse> listarCitasPorMedico(Long medicoId, LocalDate fecha);

    List<CitaResponse> listarHistorialPaciente(Long pacienteId);

    /**
     * Lista las citas del médico asociado al usuario autenticado.
     *
     * @param username Username del usuario logueado.
     * @return Lista de citas del médico.
     */
    List<CitaResponse> listarCitasPorUsuarioMedico(String username);
}