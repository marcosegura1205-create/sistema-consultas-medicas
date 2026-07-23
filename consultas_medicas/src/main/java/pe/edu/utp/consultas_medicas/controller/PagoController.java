package pe.edu.utp.consultas_medicas.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import pe.edu.utp.consultas_medicas.dto.request.PagoRequest;
import pe.edu.utp.consultas_medicas.dto.response.PagoResponse;
import pe.edu.utp.consultas_medicas.model.entity.Pago;
import pe.edu.utp.consultas_medicas.service.PagoService;
import pe.edu.utp.consultas_medicas.dto.request.CambioEstadoPagoRequest;

import java.io.IOException;
import java.util.List;
import java.util.Base64;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    /**
     * Registrar pago (pasarela simulada). Acepta JSON (sin comprobante).
     */
    @PostMapping(consumes = { MediaType.APPLICATION_JSON_VALUE })
    @PreAuthorize("hasAnyRole('ADMIN','RECEPCIONISTA')")
    public ResponseEntity<PagoResponse> registrarJson(@RequestBody PagoRequest request) {
        PagoResponse response = pagoService.registrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Registrar pago con comprobante como archivo (legacy).
     */
    @PostMapping(consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
    @PreAuthorize("hasAnyRole('ADMIN','RECEPCIONISTA')")
    public ResponseEntity<PagoResponse> registrarMultipart(
            @RequestParam("citaId") Long citaId,
            @RequestParam("monto") java.math.BigDecimal monto,
            @RequestParam("medioPago") Pago.MedioPago medioPago,
            @RequestParam(value = "referencia", required = false) String referencia,
            @RequestParam("comprobante") MultipartFile comprobante
    ) throws IOException {

        String base64 = null;
        if (comprobante != null && !comprobante.isEmpty()) {
            base64 = Base64.getEncoder().encodeToString(comprobante.getBytes());
        }

        PagoRequest request = new PagoRequest();
        request.setCitaId(citaId);
        request.setMonto(monto);
        request.setMedioPago(medioPago);
        request.setReferencia(referencia);
        request.setComprobanteBase64(base64);

        PagoResponse response = pagoService.registrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Listar pagos.
     * - ADMIN/RECEPCIONISTA: todos
     * - MEDICO: solo los pagos de sus citas (se filtra por medicoId recibido en query)
     */
   @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','RECEPCIONISTA')")
    public ResponseEntity<List<PagoResponse>> listar(
            @RequestParam(value = "medicoId", required = false) Long medicoId,
            org.springframework.security.core.Authentication authentication
    ) {
        boolean esMedico = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_MEDICO"));

        if (esMedico) {
            // El médico siempre ve solo sus propios pagos, sin importar el query param.
            return ResponseEntity.ok(pagoService.listarMisPagos());
        }

        // ADMIN/RECEPCIONISTA: todos, o filtrado por medicoId si lo mandan explícito.
        if (medicoId != null) {
            return ResponseEntity.ok(pagoService.listarPorMedico(medicoId));
        }
        return ResponseEntity.ok(pagoService.listarTodos());
    }

    @PutMapping("/{pagoId}/estado")
    @PreAuthorize("hasAnyRole('ADMIN','RECEPCIONISTA')")
    public ResponseEntity<PagoResponse> cambiarEstado(
            @PathVariable Long pagoId,
            @RequestBody CambioEstadoPagoRequest request
    ) {
        return ResponseEntity.ok(pagoService.cambiarEstado(pagoId, request.getEstadoPago()));
    }
}


