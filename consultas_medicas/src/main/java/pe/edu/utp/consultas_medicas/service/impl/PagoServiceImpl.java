package pe.edu.utp.consultas_medicas.service.impl;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.edu.utp.consultas_medicas.dto.request.PagoRequest;
import pe.edu.utp.consultas_medicas.dto.response.PagoResponse;
import pe.edu.utp.consultas_medicas.exception.ResourceNotFoundException;
import pe.edu.utp.consultas_medicas.model.entity.Cita;
import pe.edu.utp.consultas_medicas.model.entity.Pago;

import pe.edu.utp.consultas_medicas.repository.CitaRepository;
import pe.edu.utp.consultas_medicas.repository.PagoRepository;
import pe.edu.utp.consultas_medicas.repository.UsuarioRepository;
import pe.edu.utp.consultas_medicas.service.PagoService;
import pe.edu.utp.consultas_medicas.repository.MedicoRepository;

import java.util.List;

@Service
@Transactional
public class PagoServiceImpl implements PagoService {

    private final PagoRepository pagoRepository;
    private final CitaRepository citaRepository;
    private final UsuarioRepository usuarioRepository;
    private final MedicoRepository medicoRepository;


    public PagoServiceImpl(PagoRepository pagoRepository, CitaRepository citaRepository,
                            UsuarioRepository usuarioRepository, MedicoRepository medicoRepository) {
        this.pagoRepository = pagoRepository;
        this.citaRepository = citaRepository;
        this.usuarioRepository = usuarioRepository;
        this.medicoRepository = medicoRepository;
    }


    @Override
    public PagoResponse registrar(PagoRequest request) {

        Cita cita = citaRepository.findById(request.getCitaId())
                .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada con ID: " + request.getCitaId()));

        Pago pago = new Pago();
        pago.setCita(cita);
        pago.setMonto(request.getMonto());
        pago.setMedioPago(request.getMedioPago());
        pago.setReferencia(request.getReferencia());
        pago.setComprobanteBase64(request.getComprobanteBase64());
        pago.setEstadoPago(Pago.EstadoPago.PENDIENTE);

        Pago guardado = pagoRepository.save(pago);
        return toResponse(guardado);
    }

    @Override
    public List<PagoResponse> listarTodos() {
        return pagoRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public List<PagoResponse> listarPorMedico(Long medicoId) {
        return pagoRepository.findByCitaMedicoId(medicoId).stream().map(this::toResponse).toList();
    }

    @Override
    public List<PagoResponse> listarMisPagos() {
        var authName = SecurityContextHolder.getContext().getAuthentication().getName();

        var medico = medicoRepository.findByUsuarioUsername(authName)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró un médico vinculado al usuario: " + authName));

        return listarPorMedico(medico.getId());
    }


    @Override
    public PagoResponse cambiarEstado(Long pagoId, Pago.EstadoPago estado) {
        Pago pago = pagoRepository.findById(pagoId)
                .orElseThrow(() -> new ResourceNotFoundException("Pago no encontrado con ID: " + pagoId));

        pago.setEstadoPago(estado);
        pago.setActualizadoEn(java.time.LocalDateTime.now());
        return toResponse(pagoRepository.save(pago));
    }

    private PagoResponse toResponse(Pago pago) {
        PagoResponse response = new PagoResponse();
        response.setId(pago.getId());
        response.setCitaId(pago.getCita().getId());
        response.setMonto(pago.getMonto());
        response.setMedioPago(pago.getMedioPago());
        response.setReferencia(pago.getReferencia());
        response.setEstadoPago(pago.getEstadoPago());
        response.setCreadoEn(pago.getCreadoEn());
        response.setActualizadoEn(pago.getActualizadoEn());
        response.setComprobanteBase64(pago.getComprobanteBase64());

        Cita.EstadoCita estadoCita = pago.getCita().getEstado();
        response.setEstadoCita(estadoCita);
        return response;
    }
}

