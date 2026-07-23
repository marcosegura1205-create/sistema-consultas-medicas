package pe.edu.utp.consultas_medicas.service;

import org.springframework.web.multipart.MultipartFile;
import pe.edu.utp.consultas_medicas.dto.request.PagoRequest;
import pe.edu.utp.consultas_medicas.dto.response.PagoResponse;
import pe.edu.utp.consultas_medicas.model.entity.Pago;

import java.util.List;

public interface PagoService {

    PagoResponse registrar(PagoRequest request);

    List<PagoResponse> listarTodos();

    List<PagoResponse> listarPorMedico(Long medicoId);

    List<PagoResponse> listarMisPagos();

    PagoResponse cambiarEstado(Long pagoId, Pago.EstadoPago estado);

}


