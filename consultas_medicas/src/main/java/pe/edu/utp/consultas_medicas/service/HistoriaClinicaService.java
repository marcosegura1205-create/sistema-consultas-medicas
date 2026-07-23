package pe.edu.utp.consultas_medicas.service;

import pe.edu.utp.consultas_medicas.dto.request.HistoriaClinicaRequest;
import pe.edu.utp.consultas_medicas.dto.response.HistoriaClinicaResponse;

public interface HistoriaClinicaService {

    HistoriaClinicaResponse guardarParaCita(Long citaId, HistoriaClinicaRequest request);

    HistoriaClinicaResponse buscarPorCitaId(Long citaId);
}

