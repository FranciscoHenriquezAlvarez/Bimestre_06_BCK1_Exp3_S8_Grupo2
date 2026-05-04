package com.duoc.LearningPlatformValidation.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

// Clase utilizada para manejar los errores globales de la API
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Centraliza los errores para responder siempre con el mismo formato
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiErrorResponse> handleResponseStatusException(ResponseStatusException exception,
                                                                          HttpServletRequest request) {
        int statusCode = exception.getStatusCode().value();
        HttpStatus httpStatus = HttpStatus.resolve(statusCode);
        String message = exception.getReason() != null && !exception.getReason().isBlank()
                ? exception.getReason()
                : "Ocurrio un error en la solicitud";

        return ResponseEntity.status(statusCode)
                .body(crearError(
                        statusCode,
                        httpStatus != null ? httpStatus.getReasonPhrase() : "Error",
                        message,
                        request.getRequestURI()
                ));
    }

    // Responde con error 400 cuando el JSON recibido no es valido
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiErrorResponse> handleHttpMessageNotReadableException(HttpMessageNotReadableException exception,
                                                                                  HttpServletRequest request) {
        return ResponseEntity.badRequest()
                .body(crearError(
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                        "El cuerpo de la solicitud no es valido",
                        request.getRequestURI()
                ));
    }

    // Responde con error 400 cuando un parametro tiene un tipo incorrecto
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiErrorResponse> handleMethodArgumentTypeMismatchException(
            MethodArgumentTypeMismatchException exception,
            HttpServletRequest request
    ) {
        return ResponseEntity.badRequest()
                .body(crearError(
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                        "El parametro enviado no tiene el tipo esperado",
                        request.getRequestURI()
                ));
    }

    // Maneja los errores generados por @Valid y muestra el primer error encontrado para mantener la respuesta simple
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException exception,
            HttpServletRequest request
    ) {
        String message = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .findFirst()
                .orElse("Error de validacion en los datos enviados");

        return ResponseEntity.badRequest()
                .body(crearError(
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                        message,
                        request.getRequestURI()
                ));
    }

    // Evita mostrar detalles internos del sistema en la respuesta
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleGenericException(Exception exception, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(crearError(
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                        "Ocurrio un error interno en el servidor",
                        request.getRequestURI()
                ));
    }

    private ApiErrorResponse crearError(int status, String error, String message, String path) {
        return new ApiErrorResponse(LocalDateTime.now(), status, error, message, path);
    }
}
