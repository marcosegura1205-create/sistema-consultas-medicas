package pe.edu.utp.consultas_medicas.controller;

import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import pe.edu.utp.consultas_medicas.dto.request.CambioEstadoCitaRequest;
import pe.edu.utp.consultas_medicas.dto.request.CitaRequest;
import pe.edu.utp.consultas_medicas.dto.response.CitaResponse;
import pe.edu.utp.consultas_medicas.service.CitaService;


import java.time.LocalDate;
import java.util.List;

/**
 * REST Controller para gestionar citas médicas.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@RestController
@RequestMapping("/api/citas")
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'MEDICO')")
    public ResponseEntity<List<CitaResponse>> listar() {
        return ResponseEntity.ok(citaService.listarTodos());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<CitaResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(citaService.buscarPorId(id));
    }

    @GetMapping("/hoy")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<CitaResponse>> citasHoy(
            @RequestParam(value = "fecha", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        LocalDate fechaBuscar = fecha != null ? fecha : LocalDate.now();
        return ResponseEntity.ok(citaService.listarCitasDeHoy(fechaBuscar));
    }

    @GetMapping("/medico/{medicoId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'MEDICO')")
    public ResponseEntity<List<CitaResponse>> citasPorMedico(
            @PathVariable Long medicoId,
            @RequestParam(value = "fecha", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        LocalDate fechaBuscar = fecha != null ? fecha : LocalDate.now();
        return ResponseEntity.ok(citaService.listarCitasPorMedico(medicoId, fechaBuscar));
    }

    /**
     * Lista las citas del médico autenticado (para el dashboard/vista del propio médico).
     
     * Accesible solo por MEDICO.
     
     *
     * @param authentication Datos del usuario autenticado.
     * @return Lista de citas del médico logueado.
     */
    @GetMapping("/mis-citas")
    @PreAuthorize("hasRole('MEDICO')")
    public ResponseEntity<List<CitaResponse>> misCitas(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(citaService.listarCitasPorUsuarioMedico(username));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<CitaResponse> crear(
            @Valid @RequestBody CitaRequest request,
            Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.status(HttpStatus.CREATED).body(citaService.crear(request, username));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'MEDICO')")
    public ResponseEntity<CitaResponse> actualizar(@PathVariable Long id, @Valid @RequestBody CitaRequest request) {
        return ResponseEntity.ok(citaService.actualizar(id, request));
    }

    @PutMapping("/{id}/cancelar")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'MEDICO')")
    public ResponseEntity<CitaResponse> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(citaService.cancelar(id));
    }

    @PutMapping("/{id}/confirmar")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'MEDICO')")
    public ResponseEntity<CitaResponse> confirmar(@PathVariable Long id) {
        return ResponseEntity.ok(citaService.confirmar(id));
    }

    @PutMapping("/{id}/estado")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'MEDICO')")
    public ResponseEntity<CitaResponse> cambiarEstado(
            @PathVariable Long id,
            @Valid @RequestBody CambioEstadoCitaRequest request) {
        return ResponseEntity.ok(citaService.cambiarEstado(id, request.getEstado()));
    }

    @PutMapping("/{id}/reprogramar")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'MEDICO')")
    public ResponseEntity<CitaResponse> reprogramar(
            @PathVariable Long id,
            @Valid @RequestBody CitaRequest request) {
        return ResponseEntity.ok(citaService.reprogramar(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        citaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}