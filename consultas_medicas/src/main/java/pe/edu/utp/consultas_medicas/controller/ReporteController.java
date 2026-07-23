package pe.edu.utp.consultas_medicas.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.utp.consultas_medicas.model.entity.Cita;
import pe.edu.utp.consultas_medicas.model.entity.Paciente;
import pe.edu.utp.consultas_medicas.repository.CitaRepository;
import pe.edu.utp.consultas_medicas.repository.MedicoRepository;
import pe.edu.utp.consultas_medicas.repository.PacienteRepository;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * REST Controller para reportes.
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    /**
     * Repositorio de citas.
     */
    private final CitaRepository citaRepository;

    /**
     * Repositorio de médicos.
     */
    private final MedicoRepository medicoRepository;

    /**
     * Repositorio de pacientes.
     */
    private final PacienteRepository pacienteRepository;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param citaRepository    Repositorio de citas.
     * @param medicoRepository Repositorio de médicos.
     * @param pacienteRepository Repositorio de pacientes.
     */
    public ReporteController(CitaRepository citaRepository,
                          MedicoRepository medicoRepository,
                          PacienteRepository pacienteRepository) {
        this.citaRepository = citaRepository;
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
    }

    /**
     * Citas por médico.
     
     * Accesible por ADMIN y RECEPCIONISTA.
     
     *
     * @return Lista de médicos con количество de citas.
     */
    @GetMapping("/citas-por-medico")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<Map<String, Object>>> citasPorMedico() {
        List<Object[]> resultados = citaRepository.findMedicosMasSolicitados();

        List<Map<String, Object>> reporte = resultados.stream()
                .map(row -> {
                    Map<String, Object> item = new HashMap<>();
                    Long medicoId = (Long) row[0];
                    Long cantidad = (Long) row[1];

                    item.put("medicoId", medicoId);
                    item.put("cantidad", cantidad);

                    medicoRepository.findById(medicoId).ifPresent(m -> {
                        item.put("nombre", m.getNombre() + " " + m.getApellido());
                        item.put("especialidad", m.getEspecialidad());
                    });

                    return item;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(reporte);
    }

    /**
     * Pacientes registrados.
     
     * Accesible por ADMIN y RECEPCIONISTA.
     
     *
     * @return Lista de pacientes.
     */
    @GetMapping("/pacientes-registrados")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<Map<String, Object>>> pacientesRegistrados() {
        List<Paciente> pacientes = pacienteRepository.findAll();

        List<Map<String, Object>> reporte = pacientes.stream()
                .map(p -> {
                    Map<String, Object> item = new HashMap<>();
                    item.put("id", p.getId());
                    item.put("dni", p.getDni());
                    item.put("nombre", p.getNombre());
                    item.put("apellido", p.getApellido());
                    item.put("telefono", p.getTelefono());
                    item.put("email", p.getEmail());
                    return item;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(reporte);
    }

    /**
     * Citas por rango de fechas.
     
     * Accesible por ADMIN y RECEPCIONISTA.
     
     *
     * @param desde Fecha inicial.
     * @param hasta Fecha final.
     * @return Lista de citas.
     */
    @GetMapping("/citas-por-fecha")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<Map<String, Object>>> citasPorFechas(
            @RequestParam("desde") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam("hasta") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {

        List<Cita> citas = citaRepository.findCitasPorFechas(desde, hasta);

        List<Map<String, Object>> reporte = citas.stream()
                .map(c -> {
                    Map<String, Object> item = new HashMap<>();
                    item.put("id", c.getId());
                    item.put("fecha", c.getFecha());
                    item.put("hora", c.getHora());
                    item.put("estado", c.getEstado());
                    item.put("motivo", c.getMotivo());

                    if (c.getPaciente() != null) {
                        item.put("paciente", c.getPaciente().getNombre() + " " + c.getPaciente().getApellido());
                    }
                    if (c.getMedico() != null) {
                        item.put("medico", c.getMedico().getNombre() + " " + c.getMedico().getApellido());
                    }

                    return item;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(reporte);
    }

    /**
     * Médicos más solicitados.
     
     * Solo accesible por ADMIN.
     
     *
     * @return Lista de médicos ordenados por cantidad de citas.
     */
    @GetMapping("/medicos-mas-solicitados")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Map<String, Object>>> medicosMasSolicitados() {
        List<Object[]> resultados = citaRepository.findMedicosMasSolicitados();

        List<Map<String, Object>> reporte = resultados.stream()
                .map(row -> {
                    Map<String, Object> item = new HashMap<>();
                    Long medicoId = (Long) row[0];
                    Long cantidad = (Long) row[1];

                    item.put("medicoId", medicoId);
                    item.put("citas", cantidad);

                    medicoRepository.findById(medicoId).ifPresent(m -> {
                        item.put("nombre", m.getNombre() + " " + m.getApellido());
                        item.put("especialidad", m.getEspecialidad());
                    });

                    return item;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(reporte);
    }
}