package com.ingeniuri.inventarioapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice // Le dice a Spring: "Esta clase maneja errores de todos los controladores"
public class GlobalExceptionHandler {

    // Si ocurre nuestra excepción personalizada, devolvemos un 404
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleResourceNotFound(ResourceNotFoundException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("mensaje", ex.getMessage());
        body.put("estado", HttpStatus.NOT_FOUND.value());

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    // Si ocurre una validación de DTO (por ejemplo precio negativo), devolvemos un 400
    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(org.springframework.web.bind.MethodArgumentNotValidException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("estado", HttpStatus.BAD_REQUEST.value());
        body.put("mensaje", "Error de validación en los datos enviados");

        // Captura el primer error de validación
        String error = ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        body.put("detalle", error);

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }
}