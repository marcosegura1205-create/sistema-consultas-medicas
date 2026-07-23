package pe.edu.utp.consultas_medicas.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.utp.consultas_medicas.dto.request.HistoriaClinicaRequest;
import pe.edu.utp.consultas_medicas.dto.response.HistoriaClinicaResponse;
import pe.edu.utp.consultas_medicas.service.HistoriaClinicaService;

@RestController
@RequestMapping("/api/historia-clinica")
public class HistoriaClinicaController {

    private final HistoriaClinicaService historiaClinicaService;

    public HistoriaClinicaController(HistoriaClinicaService historiaClinicaService) {
        this.historiaClinicaService = historiaClinicaService;
    }

    @PutMapping("/cita/{citaId}")
    @PreAuthorize("hasAnyRole('MEDICO')")
    public ResponseEntity<HistoriaClinicaResponse> guardar(@PathVariable Long citaId,
                                                             @Valid @RequestBody HistoriaClinicaRequest request) {
        return ResponseEntity.ok(historiaClinicaService.guardarParaCita(citaId, request));
    }

    @GetMapping("/cita/{citaId}")
    @PreAuthorize("hasAnyRole('MEDICO', 'ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<HistoriaClinicaResponse> buscarPorCita(@PathVariable Long citaId) {
        return ResponseEntity.ok(historiaClinicaService.buscarPorCitaId(citaId));
    }
}

