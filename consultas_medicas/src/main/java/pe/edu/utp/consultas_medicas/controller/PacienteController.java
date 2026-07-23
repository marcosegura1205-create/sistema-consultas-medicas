package pe.edu.utp.consultas_medicas.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.utp.consultas_medicas.dto.request.PacienteRequest;
import pe.edu.utp.consultas_medicas.dto.response.CitaResponse;
import pe.edu.utp.consultas_medicas.dto.response.PacienteResponse;
import pe.edu.utp.consultas_medicas.service.CitaService;
import pe.edu.utp.consultas_medicas.service.PacienteService;

import java.util.List;

/**
 * REST Controller para gestionar pacientes.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    /**
     * Servicio de pacientes.
     */
    private final PacienteService pacienteService;

    /**
     * Servicio de citas.
     */
    private final CitaService citaService;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param pacienteService Servicio de pacientes.
     * @param citaService     Servicio de citas.
     */
    public PacienteController(PacienteService pacienteService, CitaService citaService) {
        this.pacienteService = pacienteService;
        this.citaService = citaService;
    }

    /**
     * Lista todos los pacientes.
     
     * Accesible por ADMIN y RECEPCIONISTA.
     
     *
     * @return Lista de pacientes.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA', 'MEDICO')")
    public ResponseEntity<List<PacienteResponse>> listar() {
        return ResponseEntity.ok(pacienteService.listarTodos());
    }

    /**
     * Busca un paciente por ID.
     
     * Accesible por ADMIN y RECEPCIONISTA.
     
     *
     * @param id ID del paciente.
     * @return Datos del paciente.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<PacienteResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(pacienteService.buscarPorId(id));
    }

    /**
     * Busca pacientes por término.
     
     * Accesible por ADMIN y RECEPCIONISTA.
     
     *
     * @param q Término de búsqueda.
     * @return Lista de pacientes.
     */
    @GetMapping("/buscar")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<PacienteResponse>> buscar(@RequestParam("q") String q) {
        return ResponseEntity.ok(pacienteService.buscar(q));
    }

    /**
     * Historial de citas de un paciente.
     
     * Accesible por ADMIN y RECEPCIONISTA.
     
     *
     * @param id ID del paciente.
     * @return Lista de citas.
     */
    @GetMapping("/{id}/historial")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<CitaResponse>> historial(@PathVariable Long id) {
        return ResponseEntity.ok(citaService.listarHistorialPaciente(id));
    }

    /**
     * Crea un nuevo paciente.
     
     * Accesible por ADMIN y RECEPCIONISTA.
     
     *
     * @param request Datos del paciente.
     * @return Paciente creado.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<PacienteResponse> crear(@Valid @RequestBody PacienteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pacienteService.crear(request));
    }

    /**
     * Actualiza un paciente existente.
     
     * Accesible por ADMIN y RECEPCIONISTA.
     
     *
     * @param id      ID del paciente.
     * @param request Nuevos datos.
     * @return Paciente actualizado.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<PacienteResponse> actualizar(@PathVariable Long id, @Valid @RequestBody PacienteRequest request) {
        return ResponseEntity.ok(pacienteService.actualizar(id, request));
    }

    /**
     * Elimina un paciente.
     
     * Solo accesible por ADMIN.
     
     *
     * @param id ID del paciente.
     * @return Respuesta sin contenido.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pacienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}