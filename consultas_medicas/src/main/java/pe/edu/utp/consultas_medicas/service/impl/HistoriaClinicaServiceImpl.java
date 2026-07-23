package pe.edu.utp.consultas_medicas.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.utp.consultas_medicas.dto.request.HistoriaClinicaRequest;
import pe.edu.utp.consultas_medicas.dto.response.HistoriaClinicaResponse;
import pe.edu.utp.consultas_medicas.exception.ResourceNotFoundException;
import pe.edu.utp.consultas_medicas.model.entity.Cita;
import pe.edu.utp.consultas_medicas.model.entity.HistoriaClinica;
import pe.edu.utp.consultas_medicas.repository.CitaRepository;
import pe.edu.utp.consultas_medicas.repository.HistoriaClinicaRepository;
import pe.edu.utp.consultas_medicas.service.HistoriaClinicaService;

import java.time.LocalDateTime;

@Service
@Transactional
public class HistoriaClinicaServiceImpl implements HistoriaClinicaService {

    private final HistoriaClinicaRepository historiaClinicaRepository;
    private final CitaRepository citaRepository;

    public HistoriaClinicaServiceImpl(HistoriaClinicaRepository historiaClinicaRepository,
                                        CitaRepository citaRepository) {
        this.historiaClinicaRepository = historiaClinicaRepository;
        this.citaRepository = citaRepository;
    }

    @Override
    public HistoriaClinicaResponse guardarParaCita(Long citaId, HistoriaClinicaRequest request) {
        Cita cita = citaRepository.findById(citaId)
                .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada con ID: " + citaId));

        HistoriaClinica historia = historiaClinicaRepository.findByCitaId(citaId)
                .orElseGet(() -> {
                    HistoriaClinica hc = new HistoriaClinica();
                    hc.setCita(cita);
                    return hc;
                });

        historia.setDiagnostico(request.getDiagnostico());
        historia.setTratamiento(request.getTratamiento());
        historia.setObservaciones(request.getObservaciones());
        historia.setMedicamentos(request.getMedicamentos());
        historia.setIndicaciones(request.getIndicaciones());
        historia.setPresionArterial(request.getPresionArterial());
        historia.setPeso(request.getPeso());
        historia.setTalla(request.getTalla());
        historia.setProximoControl(request.getProximoControl());
        historia.setActualizadoEn(LocalDateTime.now());

        HistoriaClinica saved = historiaClinicaRepository.save(historia);
        return toResponse(saved);
    }

    @Override
    public HistoriaClinicaResponse buscarPorCitaId(Long citaId) {
        HistoriaClinica historia = historiaClinicaRepository.findByCitaId(citaId)
                .orElseThrow(() -> new ResourceNotFoundException("Historia clínica no encontrada para cita ID: " + citaId));
        return toResponse(historia);
    }

    private HistoriaClinicaResponse toResponse(HistoriaClinica historia) {
        HistoriaClinicaResponse r = new HistoriaClinicaResponse();
        r.setId(historia.getId());
        r.setCitaId(historia.getCita() != null ? historia.getCita().getId() : null);
        r.setDiagnostico(historia.getDiagnostico());
        r.setTratamiento(historia.getTratamiento());
        r.setObservaciones(historia.getObservaciones());
        r.setMedicamentos(historia.getMedicamentos());
        r.setIndicaciones(historia.getIndicaciones());
        r.setPresionArterial(historia.getPresionArterial());
        r.setPeso(historia.getPeso());
        r.setTalla(historia.getTalla());
        r.setProximoControl(historia.getProximoControl());
        r.setCreadoEn(historia.getCreadoEn());
        r.setActualizadoEn(historia.getActualizadoEn());
        return r;
    }
}

