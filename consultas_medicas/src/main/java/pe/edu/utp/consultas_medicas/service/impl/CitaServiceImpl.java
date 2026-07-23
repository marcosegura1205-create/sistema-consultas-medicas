package pe.edu.utp.consultas_medicas.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.utp.consultas_medicas.dto.request.CitaRequest;
import pe.edu.utp.consultas_medicas.dto.response.CitaResponse;
import pe.edu.utp.consultas_medicas.dto.response.MedicoResponse;
import pe.edu.utp.consultas_medicas.dto.response.PacienteResponse;
import pe.edu.utp.consultas_medicas.exception.ConflictoHorarioException;
import pe.edu.utp.consultas_medicas.exception.ResourceNotFoundException;
import pe.edu.utp.consultas_medicas.exception.ValidationException;
import pe.edu.utp.consultas_medicas.model.entity.Cita;
import pe.edu.utp.consultas_medicas.model.entity.Medico;
import pe.edu.utp.consultas_medicas.model.entity.Paciente;
import pe.edu.utp.consultas_medicas.model.entity.Usuario;
import pe.edu.utp.consultas_medicas.repository.CitaRepository;
import pe.edu.utp.consultas_medicas.repository.MedicoRepository;
import pe.edu.utp.consultas_medicas.repository.PacienteRepository;
import pe.edu.utp.consultas_medicas.repository.UsuarioRepository;
import pe.edu.utp.consultas_medicas.service.CitaService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Implementación del servicio de citas médicas.
 
 * Gestiona las operaciones CRUD de citas, incluyendo validación de conflictos de horario
 * y validación de transiciones de estado.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Service
@Transactional
public class CitaServiceImpl implements CitaService {

    /**
     * Repositorio de citas.
     */
    private final CitaRepository citaRepository;

    /**
     * Repositorio de pacientes.
     */
    private final PacienteRepository pacienteRepository;

    /**
     * Repositorio de médicos.
     */
    private final MedicoRepository medicoRepository;

    /**
     * Repositorio de usuarios.
     */
    private final UsuarioRepository usuarioRepository;

    /**
     * Mapa de transiciones de estado permitidas.
     
     * Define desde qué estado se puede pasar a cuáles otros. Cualquier
     * transición no listada aquí es rechazada con {@link ValidationException}.
     
     */
    private static final Map<Cita.EstadoCita, Set<Cita.EstadoCita>> TRANSICIONES = new EnumMap<>(Cita.EstadoCita.class);

    static {
        TRANSICIONES.put(Cita.EstadoCita.PROGRAMADA, EnumSet.of(
                Cita.EstadoCita.CONFIRMADA, Cita.EstadoCita.RECHAZADA,
                Cita.EstadoCita.CANCELADA, Cita.EstadoCita.REPROGRAMADA));

        TRANSICIONES.put(Cita.EstadoCita.CONFIRMADA, EnumSet.of(
                Cita.EstadoCita.EN_CONSULTA, Cita.EstadoCita.CANCELADA, Cita.EstadoCita.REPROGRAMADA));

        TRANSICIONES.put(Cita.EstadoCita.REPROGRAMADA, EnumSet.of(
                Cita.EstadoCita.CONFIRMADA, Cita.EstadoCita.CANCELADA));

        TRANSICIONES.put(Cita.EstadoCita.EN_CONSULTA, EnumSet.of(
                Cita.EstadoCita.FINALIZADA));

        // Estados finales: no permiten más transiciones
        TRANSICIONES.put(Cita.EstadoCita.RECHAZADA, EnumSet.noneOf(Cita.EstadoCita.class));
        TRANSICIONES.put(Cita.EstadoCita.CANCELADA, EnumSet.noneOf(Cita.EstadoCita.class));
        TRANSICIONES.put(Cita.EstadoCita.FINALIZADA, EnumSet.noneOf(Cita.EstadoCita.class));
    }

    /**
     * Constructor con inyección de dependencias.
     *
     * @param citaRepository   Repositorio de citas.
     * @param pacienteRepository Repositorio de pacientes.
     * @param medicoRepository  Repositorio de médicos.
     * @param usuarioRepository  Repositorio de usuarios.
     */
    public CitaServiceImpl(CitaRepository citaRepository,
                        PacienteRepository pacienteRepository,
                        MedicoRepository medicoRepository,
                        UsuarioRepository usuarioRepository) {
        this.citaRepository = citaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Lista todas las citas.
     *
     * @return Lista de citas.
     */
    @Override
    public List<CitaResponse> listarTodos() {
        return citaRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    /**
     * Busca una cita por ID.
     *
     * @param id ID de la cita.
     * @return Datos de la cita.
     */
    @Override
    public CitaResponse buscarPorId(Long id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada con ID: " + id));
        return toResponse(cita);
    }

    /**
     * Crea una nueva cita validando conflictos de horario.
     *
     * @param request  Datos de la cita.
     * @param username Username del usuario que crea.
     * @return Cita creada.
     */
    @Override
    public CitaResponse crear(CitaRequest request, String username) {
        // Buscar entidades relacionadas
        Paciente paciente = pacienteRepository.findById(request.getPacienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con ID: " + request.getPacienteId()));

        Medico medico = medicoRepository.findById(request.getMedicoId())
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con ID: " + request.getMedicoId()));

        Usuario creador = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado: " + username));

        // Verificar conflicto de horario
        validarConflicto(medico.getId(), request.getFecha(), request.getHora(), null);

        Cita cita = new Cita();
        cita.setPaciente(paciente);
        cita.setMedico(medico);
        cita.setFecha(request.getFecha());
        cita.setHora(request.getHora());
        cita.setMotivo(request.getMotivo());
        cita.setObservaciones(request.getObservaciones());
        cita.setEstado(Cita.EstadoCita.PROGRAMADA);
        cita.setCreadoPor(creador);


        cita = citaRepository.save(cita);
        return toResponse(cita);
    }

    /**
     * Actualiza una cita existente.
     *
     * @param id      ID de la cita.
     * @param request Nuevos datos.
     * @return Cita actualizada.
     */
    @Override
    public CitaResponse actualizar(Long id, CitaRequest request) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada con ID: " + id));

        // Verificar conflicto (excluyendo la cita actual)
        validarConflicto(request.getMedicoId(), request.getFecha(), request.getHora(), id);

        // Actualizar datos
        Paciente paciente = pacienteRepository.findById(request.getPacienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado"));

        Medico medico = medicoRepository.findById(request.getMedicoId())
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado"));

        cita.setPaciente(paciente);
        cita.setMedico(medico);
        cita.setFecha(request.getFecha());
        cita.setHora(request.getHora());
        cita.setMotivo(request.getMotivo());
        cita.setObservaciones(request.getObservaciones());
        cita.setActualizadoEn(LocalDateTime.now());

        cita = citaRepository.save(cita);
        return toResponse(cita);
    }

    /**
     * Cancela una cita.
     
     * A diferencia de {@link #cambiarEstado}, este método no valida transición
     * de estado: cancelar debe estar disponible desde casi cualquier estado activo.
     
     *
     * @param id ID de la cita.
     * @return Cita cancelada.
     */
    @Override
    public CitaResponse cancelar(Long id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada con ID: " + id));

        cita.setEstado(Cita.EstadoCita.CANCELADA);
        cita.setActualizadoEn(LocalDateTime.now());

        cita = citaRepository.save(cita);
        return toResponse(cita);
    }

    /**
     * Confirma una cita (cambia estado a CONFIRMADA).
     *
     * @param id ID de la cita.
     * @return Cita confirmada.
     */
    @Override
    public CitaResponse confirmar(Long id) {
        return cambiarEstado(id, Cita.EstadoCita.CONFIRMADA.name());
    }

    /**
     * Cambia el estado de una cita, validando que la transición sea permitida
     * según el flujo definido en {@link #TRANSICIONES}.
     *
     * @param id       ID de la cita.
     * @param estadoRaw Nuevo estado (string, admite alias como "COMPLETADA").
     * @return Cita actualizada.
     */
    @Override
    public CitaResponse cambiarEstado(Long id, String estadoRaw) {
        Cita.EstadoCita nuevoEstado = normalizarEstado(estadoRaw);

        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada con ID: " + id));

        validarTransicion(cita.getEstado(), nuevoEstado);

        cita.setEstado(nuevoEstado);
        cita.setActualizadoEn(LocalDateTime.now());
        Cita saved = citaRepository.save(cita);
        return toResponse(saved);
    }

    /**
     * Valida que el cambio de un estado a otro esté permitido por el flujo de negocio.
     *
     * @param actual Estado actual de la cita.
     * @param nuevo  Estado destino solicitado.
     */
    private void validarTransicion(Cita.EstadoCita actual, Cita.EstadoCita nuevo) {
        Set<Cita.EstadoCita> permitidos = TRANSICIONES.getOrDefault(actual, EnumSet.noneOf(Cita.EstadoCita.class));
        if (!permitidos.contains(nuevo)) {
            throw new ValidationException("No se puede cambiar de " + actual + " a " + nuevo);
        }
    }

    /**
     * Normaliza el string de estado recibido, soportando alias legacy del frontend.
     *
     * @param estadoRaw Estado recibido como texto.
     * @return Estado normalizado del enum.
     */
    private Cita.EstadoCita normalizarEstado(String estadoRaw) {
        if (estadoRaw == null) {
            throw new ValidationException("El estado es obligatorio");
        }

        String e = estadoRaw.trim().toUpperCase();

        // Alias soportados desde frontend
        if (e.equals("COMPLETADA")) {
            return Cita.EstadoCita.FINALIZADA;
        }

        return switch (e) {
            case "PROGRAMADA" -> Cita.EstadoCita.PROGRAMADA;
            case "CONFIRMADA" -> Cita.EstadoCita.CONFIRMADA;
            case "CANCELADA" -> Cita.EstadoCita.CANCELADA;
            case "FINALIZADA" -> Cita.EstadoCita.FINALIZADA;
            case "REPROGRAMADA" -> Cita.EstadoCita.REPROGRAMADA;
            case "RECHAZADA" -> Cita.EstadoCita.RECHAZADA;
            case "EN_CONSULTA" -> Cita.EstadoCita.EN_CONSULTA;
            default -> throw new ValidationException("Estado no válido: " + estadoRaw);
        };
    }

    @Override
    public CitaResponse cancelarCita(Long id) {
        return cancelar(id);
    }

    /**
     * Reprograma una cita (cambia fecha/hora si no hay conflicto).

     *
     * @param id     ID de la cita.
     * @param request Nueva fecha y hora.
     * @return Cita reprogramada.
     */
    @Override
    public CitaResponse reprogramar(Long id, CitaRequest request) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada con ID: " + id));

        // Verificar conflicto
        validarConflicto(cita.getMedico().getId(), request.getFecha(), request.getHora(), id);

        cita.setFecha(request.getFecha());
        cita.setHora(request.getHora());
        cita.setEstado(Cita.EstadoCita.REPROGRAMADA);
        cita.setActualizadoEn(LocalDateTime.now());

        cita = citaRepository.save(cita);
        return toResponse(cita);
    }

    /**
     * Elimina una cita físicamente.
     *
     * @param id ID de la cita.
     */
    @Override
    public void eliminar(Long id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada con ID: " + id));
        citaRepository.delete(cita);
    }

    /**
     * Lista las citas del día.
     *
     * @param fecha Fecha de búsqueda.
     * @return Lista de citas.
     */
    @Override
    public List<CitaResponse> listarCitasDeHoy(LocalDate fecha) {
        return citaRepository.findCitasDeHoy(fecha).stream()
                .map(this::toResponse)
                .toList();
    }

    /**
     * Lista las citas de un médico.
     *
     * @param medicoId ID del médico.
     * @param fecha  Fecha de búsqueda.
     * @return Lista de citas.
     */
    @Override
    public List<CitaResponse> listarCitasPorMedico(Long medicoId, LocalDate fecha) {
        return citaRepository.findByMedicoAndFecha(medicoId, fecha).stream()
                .map(this::toResponse)
                .toList();
    }

    /**
     * Lista el historial de citas de un paciente.
     *
     * @param pacienteId ID del paciente.
     * @return Lista de citas.
     */
    @Override
    public List<CitaResponse> listarHistorialPaciente(Long pacienteId) {
        return citaRepository.findHistorialPaciente(pacienteId).stream()
                .map(this::toResponse)
                .toList();
    }

    /**
     * Lista las citas del médico asociado al usuario autenticado.
     *
     * @param username Username del usuario logueado (rol MEDICO).
     * @return Lista de citas del médico.
     */
  @Override
    public List<CitaResponse> listarCitasPorUsuarioMedico(String username) {
        Medico medico = medicoRepository.findByUsuarioUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado para el usuario: " + username));

        return citaRepository.findByMedicoIdOrderByFechaAscHoraAsc(medico.getId()).stream()
                .map(this::toResponse)
                .toList();
    }

    /**
     * Valida que no haya conflicto de horario.
     *
     * @param medicoId ID del médico.
     * @param fecha   Fecha de la cita.
     * @param hora   Hora de la cita.
     * @param excludeId ID a excluir (para updates).
     */
    private void validarConflicto(Long medicoId, LocalDate fecha, LocalTime hora, Long excludeId) {
        var conflicto = citaRepository.findCitaConflicto(medicoId, fecha, hora);
        if (conflicto.isPresent()) {
            Cita c = conflicto.get();
            if (excludeId == null || !c.getId().equals(excludeId)) {
                throw new ConflictoHorarioException(
                        "El médico ya tiene una cita programada en esa fecha y hora"
                );
            }
        }
    }

    /**
     * Convierte entidad a DTO de respuesta.
     *
     * @param cita Entidad.
     * @return DTO.
     */
    private CitaResponse toResponse(Cita cita) {
        CitaResponse response = new CitaResponse();
        response.setId(cita.getId());
        response.setFecha(cita.getFecha());
        response.setHora(cita.getHora());
        response.setEstado(cita.getEstado());
        response.setMotivo(cita.getMotivo());
        response.setObservaciones(cita.getObservaciones());

        response.setCreadoEn(cita.getCreadoEn());
        response.setActualizadoEn(cita.getActualizadoEn());

        if (cita.getCreadoPor() != null) {
            response.setCreadoPor(cita.getCreadoPor().getUsername());
        }

        // Datos del paciente
        if (cita.getPaciente() != null) {
            PacienteResponse paciente = new PacienteResponse();
            paciente.setId(cita.getPaciente().getId());
            paciente.setDni(cita.getPaciente().getDni());
            paciente.setNombre(cita.getPaciente().getNombre());
            paciente.setApellido(cita.getPaciente().getApellido());
            response.setPaciente(paciente);
        }

        // Datos del médico
        if (cita.getMedico() != null) {
            MedicoResponse medico = new MedicoResponse();
            medico.setId(cita.getMedico().getId());
            medico.setNombre(cita.getMedico().getNombre());
            medico.setApellido(cita.getMedico().getApellido());
            medico.setEspecialidad(cita.getMedico().getEspecialidad());
            response.setMedico(medico);
        }

        return response;
    }
}