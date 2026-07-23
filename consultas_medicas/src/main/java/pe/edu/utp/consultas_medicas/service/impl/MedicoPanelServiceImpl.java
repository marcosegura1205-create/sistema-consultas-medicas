package pe.edu.utp.consultas_medicas.service.impl;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.utp.consultas_medicas.dto.request.CambioEstadoCitaDoctorRequest;
import pe.edu.utp.consultas_medicas.dto.request.FinalizarConsultaRequest;
import pe.edu.utp.consultas_medicas.dto.response.CitaResponse;
import pe.edu.utp.consultas_medicas.dto.request.HistoriaClinicaRequest;
import pe.edu.utp.consultas_medicas.dto.response.HistoriaClinicaResponse;
import pe.edu.utp.consultas_medicas.exception.ValidationException;
import pe.edu.utp.consultas_medicas.model.entity.Cita;
import pe.edu.utp.consultas_medicas.model.entity.HistoriaClinica;
import pe.edu.utp.consultas_medicas.model.entity.Usuario;
import pe.edu.utp.consultas_medicas.repository.CitaRepository;
import pe.edu.utp.consultas_medicas.repository.UsuarioRepository;
import pe.edu.utp.consultas_medicas.repository.HistoriaClinicaRepository;
import pe.edu.utp.consultas_medicas.repository.PagoRepository;
import pe.edu.utp.consultas_medicas.service.CitaService;
import pe.edu.utp.consultas_medicas.service.HistoriaClinicaService;
import pe.edu.utp.consultas_medicas.service.MedicoPanelService;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class MedicoPanelServiceImpl implements MedicoPanelService {

    private final CitaRepository citaRepository;
    private final UsuarioRepository usuarioRepository;
    private final HistoriaClinicaService historiaClinicaService;
    private final PagoRepository pagoRepository;


    private Long getMedicoIdDesdeUsuario(Usuario usuario) {
        if (usuario == null || usuario.getUsername() == null) {
            return null;
        }
        try {
            return Long.parseLong(usuario.getUsername());
        } catch (Exception ignored) {
            return null;
        }
    }

    private Usuario obtenerMedicoDesdeJWT() {
        try {
            var auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth == null || auth.getName() == null) {
                return null;
            }
            return usuarioRepository.findByUsername(auth.getName()).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }


    public MedicoPanelServiceImpl(CitaRepository citaRepository,
                                   UsuarioRepository usuarioRepository,
                                   HistoriaClinicaService historiaClinicaService,
                                   PagoRepository pagoRepository) {
        this.citaRepository = citaRepository;
        this.usuarioRepository = usuarioRepository;
        this.historiaClinicaService = historiaClinicaService;
        this.pagoRepository = pagoRepository;
    }


    @Override
    public List<CitaResponse> listarMisCitasPorFecha(LocalDate fecha) {
        Usuario medicoUsuario = obtenerMedicoDesdeJWT();
        Long medicoId = medicoUsuario != null ? getMedicoIdDesdeUsuario(medicoUsuario) : null;
        if (medicoId == null) {
            return List.of();
        }
        return citaRepository.findByMedicoAndFecha(medicoId, fecha).stream().map(this::toResponse).toList();
    }

    @Override
    public CitaResponse cambiarEstadoCita(Long citaId, CambioEstadoCitaDoctorRequest request) {
        Cita cita = citaRepository.findById(citaId)
                .orElseThrow(() -> new pe.edu.utp.consultas_medicas.exception.ResourceNotFoundException("Cita no encontrada con ID: " + citaId));

        if (request.getEstado() == Cita.EstadoCita.RECHAZADA) {
            if (request.getMotivoRechazo() == null || request.getMotivoRechazo().isBlank()) {
                throw new ValidationException("El motivo de rechazo es obligatorio");
            }
            cita.setMotivoRechazo(request.getMotivoRechazo());
        }

        cita.setEstado(request.getEstado());
        cita.setActualizadoEn(LocalDateTime.now());
        Cita saved = citaRepository.save(cita);
        return toResponse(saved);
    }

    @Override
    public CitaResponse iniciarConsulta(Long citaId) {
        Cita cita = citaRepository.findById(citaId)
                .orElseThrow(() -> new pe.edu.utp.consultas_medicas.exception.ResourceNotFoundException("Cita no encontrada con ID: " + citaId));

        cita.setEstado(Cita.EstadoCita.EN_CONSULTA);
        cita.setActualizadoEn(LocalDateTime.now());
        Cita saved = citaRepository.save(cita);
        return toResponse(saved);
    }

    @Override
    public CitaResponse finalizarConsulta(Long citaId, FinalizarConsultaRequest request) {
        Cita cita = citaRepository.findById(citaId)
                .orElseThrow(() -> new pe.edu.utp.consultas_medicas.exception.ResourceNotFoundException("Cita no encontrada con ID: " + citaId));

        // guardar historia
        HistoriaClinicaRequest hcReq = new HistoriaClinicaRequest();
        hcReq.setDiagnostico(request.getDiagnostico());
        hcReq.setTratamiento(request.getTratamiento());
        hcReq.setObservaciones(request.getObservaciones());
        hcReq.setMedicamentos(request.getMedicamentos());
        hcReq.setIndicaciones(request.getIndicaciones());
        hcReq.setPresionArterial(request.getPresionArterial());
        hcReq.setPeso(request.getPeso());
        hcReq.setTalla(request.getTalla());
        hcReq.setProximoControl(request.getProximoControl());

        historiaClinicaService.guardarParaCita(citaId, hcReq);

        cita.setEstado(Cita.EstadoCita.FINALIZADA);
        cita.setActualizadoEn(LocalDateTime.now());
        Cita saved = citaRepository.save(cita);

        boolean yaExistePago = false;
        if (!yaExistePago) {
            pe.edu.utp.consultas_medicas.model.entity.Pago p = new pe.edu.utp.consultas_medicas.model.entity.Pago();
            p.setCita(saved);
            p.setMonto(java.math.BigDecimal.ZERO);
            p.setMedioPago(pe.edu.utp.consultas_medicas.model.entity.Pago.MedioPago.YAPE);
            p.setReferencia(null);
            p.setComprobanteBase64(null);
            p.setEstadoPago(pe.edu.utp.consultas_medicas.model.entity.Pago.EstadoPago.PENDIENTE);
            p.setCreadoEn(java.time.LocalDateTime.now());
            p.setActualizadoEn(null);
            // Guardar el pago pendiente en BD
            pagoRepository.save(p);
        }


        return toResponse(saved);

    }

    private CitaResponse toResponse(Cita cita) {
        CitaResponse r = new CitaResponse();
        r.setId(cita.getId());
        r.setFecha(cita.getFecha());
        r.setHora(cita.getHora());
        r.setEstado(cita.getEstado());
        r.setMotivo(cita.getMotivo());
        r.setObservaciones(cita.getObservaciones());
        r.setCreadoEn(cita.getCreadoEn());
        r.setActualizadoEn(cita.getActualizadoEn());
        if (cita.getPaciente() != null) {
            pe.edu.utp.consultas_medicas.dto.response.PacienteResponse pr = new pe.edu.utp.consultas_medicas.dto.response.PacienteResponse();
            pr.setId(cita.getPaciente().getId());
            pr.setDni(cita.getPaciente().getDni());
            pr.setNombre(cita.getPaciente().getNombre());
            pr.setApellido(cita.getPaciente().getApellido());
            r.setPaciente(pr);
        }
        if (cita.getMedico() != null) {
            pe.edu.utp.consultas_medicas.dto.response.MedicoResponse mr = new pe.edu.utp.consultas_medicas.dto.response.MedicoResponse();
            mr.setId(cita.getMedico().getId());
            mr.setNombre(cita.getMedico().getNombre());
            mr.setApellido(cita.getMedico().getApellido());
            mr.setEspecialidad(cita.getMedico().getEspecialidad());
            r.setMedico(mr);
        }
        return r;
    }
}

