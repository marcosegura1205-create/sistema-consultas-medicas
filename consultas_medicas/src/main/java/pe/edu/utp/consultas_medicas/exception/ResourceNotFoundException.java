package pe.edu.utp.consultas_medicas.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Excepción personalizada para recursos no encontrados.
 
 * Se lanza cuando se intenta acceder a un recurso (entidad) que no existe
 * en la base de datos. Retorna HTTP 404 Not Found.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructor con mensaje de error.
     *
     * @param message Mensaje descriptivo del error.
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructor con mensaje y causa.
     *
     * @param message Mensaje descriptivo del error.
     * @param cause   Causa de la excepción.
     */
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}