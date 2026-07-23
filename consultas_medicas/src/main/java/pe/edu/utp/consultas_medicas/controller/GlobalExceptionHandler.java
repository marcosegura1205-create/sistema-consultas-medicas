package pe.edu.utp.consultas_medicas.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pe.edu.utp.consultas_medicas.exception.ConflictoHorarioException;
import pe.edu.utp.consultas_medicas.exception.ResourceNotFoundException;
import pe.edu.utp.consultas_medicas.exception.ValidationException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.time.Instant;
import java.util.stream.Collectors;

/**
 * Manejador global de excepciones para APIs REST.
 
 * Responde siempre en formato JSON: {@code {"error","status","timestamp"}}.
 
 *
 * @author Sistema de Consultas Médicas
 * @version 1.0
 * @since 2026
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja errores de validación de argumentos.
     *
     * @param ex Excepción de validación.
     * @return Respuesta JSON con status 400.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(msg, HttpStatus.BAD_REQUEST.value(), Instant.now().toString()));
    }

    /**
     * Maneja errores de acceso denegado (sin permisos).
     *
     * @param ex Excepción de acceso denegado.
     * @return Respuesta JSON con status 403.
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<?> handleAccessDenied(AccessDeniedException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(new ErrorResponse("No tienes permisos para realizar esta acción", HttpStatus.FORBIDDEN.value(), Instant.now().toString()));
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<?> handleAuthorizationDenied(AuthorizationDeniedException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(new ErrorResponse("No tienes permisos para realizar esta acción", HttpStatus.FORBIDDEN.value(), Instant.now().toString()));
    }

    /**
     * Maneja credenciales inválidas.
     *
     * @param ex Excepción de credenciales.
     * @return Respuesta JSON con status 400.
     */
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<?> handleBadCredentials(BadCredentialsException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST.value(), Instant.now().toString()));
    }

    /**
     * Maneja recursos no encontrados.
     *
     * @param ex Excepción de recurso no encontrado.
     * @return Respuesta JSON con status 404.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> handleNotFound(ResourceNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND.value(), Instant.now().toString()));
    }

    /**
     * Maneja conflictos de horario.
     *
     * @param ex Excepción de conflicto de horario.
     * @return Respuesta JSON con status 409.
     */
    @ExceptionHandler(ConflictoHorarioException.class)
    public ResponseEntity<?> handleConflicto(ConflictoHorarioException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ErrorResponse(ex.getMessage(), HttpStatus.CONFLICT.value(), Instant.now().toString()));
    }

    /**
     * Maneja errores de validación de negocio.
     *
     * @param ex Excepción de validación.
     * @return Respuesta JSON con status 400.
     */
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<?> handleValidationException(ValidationException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST.value(), Instant.now().toString()));
    }

    /**
     * Maneja cualquier excepción no contemplada.
     *
     * @param ex Excepción genérica.
     * @return Respuesta JSON con status 500.
     */
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<?> handleMaxUploadSize(MaxUploadSizeExceededException ex) {
        return ResponseEntity.status(HttpStatus.PAYLOAD_TOO_LARGE)
                .body(new ErrorResponse("El archivo es demasiado grande. Tamaño máximo permitido: 10MB",
                        HttpStatus.PAYLOAD_TOO_LARGE.value(), Instant.now().toString()));
    }

    /**
     * DTO interno para formato de error.
     */
    private record ErrorResponse(String error, int status, String timestamp) {
    }
}

