package pe.edu.utp.consultas_medicas.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Excepción personalizada para conflictos de horario en citas médicas.
 
 * Se lanza cuando se intenta agendar una cita y el médico ya tiene
 * otra cita programada en la misma fecha y hora. Retorna HTTP 409 Conflict.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@ResponseStatus(HttpStatus.CONFLICT)
public class ConflictoHorarioException extends RuntimeException {

    /**
     * Constructor con mensaje de error.
     *
     * @param message Mensaje descriptivo del conflicto.
     */
    public ConflictoHorarioException(String message) {
        super(message);
    }

    /**
     * Constructor con mensaje y causa.
     *
     * @param message Mensaje descriptivo del conflicto.
     * @param cause   Causa de la excepción.
     */
    public ConflictoHorarioException(String message, Throwable cause) {
        super(message, cause);
    }
}