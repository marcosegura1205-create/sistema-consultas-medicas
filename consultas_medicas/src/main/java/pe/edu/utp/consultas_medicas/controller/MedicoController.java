package pe.edu.utp.consultas_medicas.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.utp.consultas_medicas.dto.request.HorarioRequest;
import pe.edu.utp.consultas_medicas.dto.request.MedicoRequest;
import pe.edu.utp.consultas_medicas.dto.response.HorarioResponse;
import pe.edu.utp.consultas_medicas.dto.response.MedicoResponse;
import pe.edu.utp.consultas_medicas.service.MedicoService;

import java.util.List;

/**
 * REST Controller para gestionar médicos.
 
 * Endpoints para CRUD de médicos y horarios.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    /**
     * Servicio de médicos.
     */
    private final MedicoService medicoService;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param medicoService Servicio de médicos.
     */
    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    /**
     * Lista todos los médicos activos.
     
     * Accesible por ADMIN y RECEPCIONISTA.
     
     *
     * @return Lista de médicos.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<MedicoResponse>> listar() {
        return ResponseEntity.ok(medicoService.listarTodos());
    }

    @GetMapping("/activos")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<MedicoResponse>> listarActivos() {
        return ResponseEntity.ok(medicoService.listarActivos());
    }

    /**
     * Busca un médico por ID.
     
     * Accesible por ADMIN y RECEPCIONISTA.
     
     *
     * @param id ID del médico.
     * @return Datos del médico.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<MedicoResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(medicoService.buscarPorId(id));
    }

    /**
     * Lista los horarios de un médico.
     
     * Accesible por ADMIN y RECEPCIONISTA.
     
     *
     * @param id ID del médico.
     * @return Lista de horarios.
     */
    @GetMapping("/{id}/horarios")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<HorarioResponse>> listarHorarios(@PathVariable Long id) {
        return ResponseEntity.ok(medicoService.listarHorarios(id));
    }

    /**
     * Crea un nuevo médico.
     
     * Solo accesible por ADMIN.
     
     *
     * @param request Datos del médico.
     * @return Médico creado.
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MedicoResponse> crear(@Valid @RequestBody MedicoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(medicoService.crear(request));
    }

    /**
     * Actualiza un médico existente.
     
     * Solo accesible por ADMIN.
     
     *
     * @param id      ID del médico.
     * @param request Nuevos datos.
     * @return Médico actualizado.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MedicoResponse> actualizar(@PathVariable Long id, @Valid @RequestBody MedicoRequest request) {
        return ResponseEntity.ok(medicoService.actualizar(id, request));
    }

    /**
     * Elimina un médico.
     
     * Solo accesible por ADMIN. Desactivación lógica.
     
     *
     * @param id ID del médico.
     * @return Respuesta sin contenido.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        medicoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Agrega un horario a un médico.
     
     * Solo accesible por ADMIN.
     
     *
     * @param id      ID del médico.
     * @param request Datos del horario.
     * @return Horario creado.
     */
    @PostMapping("/{id}/horarios")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<HorarioResponse> agregarHorario(@PathVariable Long id, @Valid @RequestBody HorarioRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(medicoService.agregarHorario(id, request));
    }

    /**
     * Elimina un horario.
     
     * Solo accesible por ADMIN.
     
     *
     * @param id        ID del médico.
     * @param horarioId ID del horario.
     * @return Respuesta sin contenido.
     */
    @DeleteMapping("/{id}/horarios/{horarioId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminarHorario(@PathVariable Long id, @PathVariable Long horarioId) {
        medicoService.eliminarHorario(id, horarioId);
        return ResponseEntity.noContent().build();
    }
}