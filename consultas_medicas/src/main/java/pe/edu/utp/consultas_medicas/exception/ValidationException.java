package pe.edu.utp.consultas_medicas.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Excepción personalizada para errores de validación.
 
 * Se lanza cuando los datos de entrada no cumplen con las validaciones
 * requeridas. Retorna HTTP 400 Bad Request.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ValidationException extends RuntimeException {

    /**
     * Constructor con mensaje de error.
     *
     * @param message Mensaje descriptivo del error de validación.
     */
    public ValidationException(String message) {
        super(message);
    }

    /**
     * Constructor con mensaje y causa.
     *
     * @param message Mensaje descriptivo del error de validación.
     * @param cause   Causa de la excepción.
     */
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}