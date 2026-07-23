package pe.edu.utp.consultas_medicas.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.utp.consultas_medicas.dto.request.CambioEstadoCitaDoctorRequest;
import pe.edu.utp.consultas_medicas.dto.request.FinalizarConsultaRequest;
import pe.edu.utp.consultas_medicas.dto.response.CitaResponse;
import pe.edu.utp.consultas_medicas.service.MedicoPanelService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/medico")
public class MedicoPanelController {

    private final MedicoPanelService medicoPanelService;

    public MedicoPanelController(MedicoPanelService medicoPanelService) {
        this.medicoPanelService = medicoPanelService;
    }

    /**
     * Lista mis citas por fecha (vista del médico).
     */
    @GetMapping("/citas")
    @PreAuthorize("hasRole('MEDICO')")
    public ResponseEntity<List<CitaResponse>> misCitas(
            @RequestParam(value = "fecha", required = false) LocalDate fecha) {
        LocalDate f = fecha != null ? fecha : LocalDate.now();
        return ResponseEntity.ok(medicoPanelService.listarMisCitasPorFecha(f));
    }

    @PutMapping("/cita/{citaId}/estado")
    @PreAuthorize("hasRole('MEDICO')")
    public ResponseEntity<CitaResponse> cambiarEstado(
            @PathVariable Long citaId,
            @Valid @RequestBody CambioEstadoCitaDoctorRequest request) {
        return ResponseEntity.ok(medicoPanelService.cambiarEstadoCita(citaId, request));
    }

    @PutMapping("/cita/{citaId}/iniciar")
    @PreAuthorize("hasRole('MEDICO')")
    public ResponseEntity<CitaResponse> iniciarConsulta(@PathVariable Long citaId) {
        return ResponseEntity.ok(medicoPanelService.iniciarConsulta(citaId));
    }

    @PutMapping("/cita/{citaId}/finalizar")
    @PreAuthorize("hasRole('MEDICO')")
    public ResponseEntity<CitaResponse> finalizarConsulta(
            @PathVariable Long citaId,
            @Valid @RequestBody FinalizarConsultaRequest request) {
        return ResponseEntity.ok(medicoPanelService.finalizarConsulta(citaId, request));
    }
}

