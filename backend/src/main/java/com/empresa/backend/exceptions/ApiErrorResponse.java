package com.empresa.backend.exceptions;

import java.time.LocalDateTime;

/**
 * Representa la estructura de respuesta de error de la API.
 */
public class ApiErrorResponse {

    private LocalDateTime timestamp;
    private Integer status;
    private String error;
    private String message;
    private String path;

    /**
     * Constructor vacio.
     */
    public ApiErrorResponse() {
    }

    /**
     * Constructor con todos los campos.
     *
     * @param timestamp fecha y hora del error
     * @param status codigo de estado HTTP
     * @param error nombre del error HTTP
     * @param message mensaje descriptivo
     * @param path ruta de la peticion
     */
    public ApiErrorResponse(LocalDateTime timestamp, Integer status, String error, String message, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
    }

    /**
     * Obtiene la fecha y hora del error.
     *
     * @return fecha y hora del error
     */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    /**
     * Establece la fecha y hora del error.
     *
     * @param timestamp fecha y hora del error
     */
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    /**
     * Obtiene el codigo de estado HTTP.
     *
     * @return codigo de estado HTTP
     */
    public Integer getStatus() {
        return status;
    }

    /**
     * Establece el codigo de estado HTTP.
     *
     * @param status codigo de estado HTTP
     */
    public void setStatus(Integer status) {
        this.status = status;
    }

    /**
     * Obtiene el nombre del error HTTP.
     *
     * @return nombre del error HTTP
     */
    public String getError() {
        return error;
    }

    /**
     * Establece el nombre del error HTTP.
     *
     * @param error nombre del error HTTP
     */
    public void setError(String error) {
        this.error = error;
    }

    /**
     * Obtiene el mensaje descriptivo.
     *
     * @return mensaje descriptivo
     */
    public String getMessage() {
        return message;
    }

    /**
     * Establece el mensaje descriptivo.
     *
     * @param message mensaje descriptivo
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Obtiene la ruta de la peticion.
     *
     * @return ruta de la peticion
     */
    public String getPath() {
        return path;
    }

    /**
     * Establece la ruta de la peticion.
     *
     * @param path ruta de la peticion
     */
    public void setPath(String path) {
        this.path = path;
    }
}