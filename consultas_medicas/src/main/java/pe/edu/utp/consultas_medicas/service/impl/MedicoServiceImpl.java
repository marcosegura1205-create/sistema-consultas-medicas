package pe.edu.utp.consultas_medicas.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.utp.consultas_medicas.dto.request.HorarioRequest;
import pe.edu.utp.consultas_medicas.dto.request.MedicoRequest;
import pe.edu.utp.consultas_medicas.dto.response.HorarioResponse;
import pe.edu.utp.consultas_medicas.dto.response.MedicoResponse;
import pe.edu.utp.consultas_medicas.exception.ResourceNotFoundException;
import pe.edu.utp.consultas_medicas.model.entity.HorarioMedico;
import pe.edu.utp.consultas_medicas.model.entity.Medico;
import pe.edu.utp.consultas_medicas.repository.HorarioMedicoRepository;
import pe.edu.utp.consultas_medicas.repository.MedicoRepository;
import pe.edu.utp.consultas_medicas.service.MedicoService;

import java.util.List;

/**
 * Implementación del servicio de médicos.
 
 * Gestiona las operaciones CRUD de médicos y sus horarios.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@Service
@Transactional
public class MedicoServiceImpl implements MedicoService {

    /**
     * Repositorio de médicos.
     */
    private final MedicoRepository medicoRepository;

    /**
     * Repositorio de horarios.
     */
    private final HorarioMedicoRepository horarioRepository;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param medicoRepository  Repositorio de médicos.
     * @param horarioRepository Repositorio de horarios.
     */
    public MedicoServiceImpl(MedicoRepository medicoRepository, HorarioMedicoRepository horarioRepository) {
        this.medicoRepository = medicoRepository;
        this.horarioRepository = horarioRepository;
    }

    /**
     * Lista todos los médicos activos.
     *
     * @return Lista de médicos.
     */
    @Override
    public List<MedicoResponse> listarTodos() {
        return medicoRepository.findByActivoTrue().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<MedicoResponse> listarActivos() {
        return listarTodos();
    }

    /**
     * Busca un médico por ID.
     *
     * @param id ID del médico.
     * @return Datos del médico.
     */
    @Override
    public MedicoResponse buscarPorId(Long id) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con ID: " + id));
        return toResponse(medico);
    }

    /**
     * Crea un nuevo médico.
     *
     * @param request Datos del médico.
     * @return Médico creado.
     */
    @Override
    public MedicoResponse crear(MedicoRequest request) {
        Medico medico = new Medico();
        medico.setNombre(request.getNombre());
        medico.setApellido(request.getApellido());
        medico.setEspecialidad(request.getEspecialidad());
        medico.setColegiatura(request.getColegiatura());
        medico.setTelefono(request.getTelefono());
        medico.setEmail(request.getEmail());
        medico.setActivo(true);

        medico = medicoRepository.save(medico);
        return toResponse(medico);
    }

    /**
     * Actualiza un médico existente.
     *
     * @param id      ID del médico.
     * @param request Nuevos datos.
     * @return Médico actualizado.
     */
    @Override
    public MedicoResponse actualizar(Long id, MedicoRequest request) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con ID: " + id));

        medico.setNombre(request.getNombre());
        medico.setApellido(request.getApellido());
        medico.setEspecialidad(request.getEspecialidad());
        medico.setColegiatura(request.getColegiatura());
        medico.setTelefono(request.getTelefono());
        medico.setEmail(request.getEmail());

        medico = medicoRepository.save(medico);
        return toResponse(medico);
    }

    /**
     * Elimina un médico (desactivación lógica).
     *
     * @param id ID del médico.
     */
    @Override
    public void eliminar(Long id) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con ID: " + id));
        medico.setActivo(false);
        medicoRepository.save(medico);
    }

    /**
     * Lista los horarios de un médico.
     *
     * @param medicoId ID del médico.
     * @return Lista de horarios.
     */
    @Override
    public List<HorarioResponse> listarHorarios(Long medicoId) {
        return horarioRepository.findByMedicoIdAndActivoTrue(medicoId).stream()
                .map(this::toHorarioResponse)
                .toList();
    }

    /**
     * Agrega un horario a un médico.
     *
     * @param medicoId    ID del médico.
     * @param request Datos del horario.
     * @return Horario creado.
     */
    @Override
    public HorarioResponse agregarHorario(Long medicoId, HorarioRequest request) {
        Medico medico = medicoRepository.findById(medicoId)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con ID: " + medicoId));

        HorarioMedico horario = new HorarioMedico();
        horario.setMedico(medico);
        horario.setDiaSemana(request.getDiaSemana());
        horario.setHoraInicio(request.getHoraInicio());
        horario.setHoraFin(request.getHoraFin());
        horario.setActivo(request.getActivo() != null ? request.getActivo() : true);

        horario = horarioRepository.save(horario);
        return toHorarioResponse(horario);
    }

    /**
     * Elimina un horario.
     *
     * @param medicoId  ID del médico.
     * @param horarioId ID del horario.
     */
    @Override
    public void eliminarHorario(Long medicoId, Long horarioId) {
        HorarioMedico horario = horarioRepository.findById(horarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Horario no encontrado con ID: " + horarioId));

        if (!horario.getMedico().getId().equals(medicoId)) {
            throw new ResourceNotFoundException("El horario no pertenece al médico");
        }

        horario.setActivo(false);
        horarioRepository.save(horario);
    }

    /**
     * Convierte entidad a DTO de respuesta.
     *
     * @param medico Entidad.
     * @return DTO.
     */
    private MedicoResponse toResponse(Medico medico) {
        MedicoResponse response = new MedicoResponse();
        response.setId(medico.getId());
        response.setNombre(medico.getNombre());
        response.setApellido(medico.getApellido());
        response.setEspecialidad(medico.getEspecialidad());
        response.setColegiatura(medico.getColegiatura());
        response.setTelefono(medico.getTelefono());
        response.setEmail(medico.getEmail());
        response.setActivo(medico.getActivo());
        response.setCreadoEn(medico.getCreadoEn());

        if (medico.getHorarios() != null) {
            response.setHorarios(
                    medico.getHorarios().stream()
                            .filter(HorarioMedico::getActivo)
                            .map(this::toHorarioResponse)
                            .toList()
            );
        }

        return response;
    }

    /**
     * Convierte horario a DTO.
     *
     * @param horario Entidad.
     * @return DTO.
     */
    private HorarioResponse toHorarioResponse(HorarioMedico horario) {
        HorarioResponse response = new HorarioResponse();
        response.setId(horario.getId());
        response.setMedicoId(horario.getMedico().getId());
        response.setDiaSemana(horario.getDiaSemana());
        response.setHoraInicio(horario.getHoraInicio());
        response.setHoraFin(horario.getHoraFin());
        response.setActivo(horario.getActivo());
        return response;
    }
}