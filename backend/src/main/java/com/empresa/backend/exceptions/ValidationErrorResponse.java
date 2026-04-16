package com.empresa.backend.exceptions;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Representa la respuesta de error de validacion de la API.
 */
public class ValidationErrorResponse {

    private LocalDateTime timestamp;
    private Integer status;
    private String error;
    private String message;
    private String path;
    private Map<String, String> validationErrors;

    /**
     * Constructor vacio.
     */
    public ValidationErrorResponse() {
    }

    /**
     * Constructor con todos los campos.
     *
     * @param timestamp fecha y hora del error
     * @param status codigo de estado HTTP
     * @param error nombre del error HTTP
     * @param message mensaje general
     * @param path ruta de la peticion
     * @param validationErrors errores de validacion por campo
     */
    public ValidationErrorResponse(LocalDateTime timestamp,
                                   Integer status,
                                   String error,
                                   String message,
                                   String path,
                                   Map<String, String> validationErrors) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.validationErrors = validationErrors;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public Map<String, String> getValidationErrors() {
        return validationErrors;
    }

    public void setValidationErrors(Map<String, String> validationErrors) {
        this.validationErrors = validationErrors;
    }
}