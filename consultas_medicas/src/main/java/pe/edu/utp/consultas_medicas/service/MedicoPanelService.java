package pe.edu.utp.consultas_medicas.service;

import pe.edu.utp.consultas_medicas.dto.request.CambioEstadoCitaDoctorRequest;
import pe.edu.utp.consultas_medicas.dto.request.FinalizarConsultaRequest;
import pe.edu.utp.consultas_medicas.dto.response.CitaResponse;

import java.util.List;

public interface MedicoPanelService {

    List<CitaResponse> listarMisCitasPorFecha(java.time.LocalDate fecha);

    CitaResponse cambiarEstadoCita(Long citaId, CambioEstadoCitaDoctorRequest request);

    CitaResponse iniciarConsulta(Long citaId);

    CitaResponse finalizarConsulta(Long citaId, FinalizarConsultaRequest request);
}

