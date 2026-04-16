package com.empresa.backend.exceptions;

/**
 * Se lanza cuando no se encuentra un recurso solicitado.
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructor con mensaje de error.
     *
     * @param message mensaje de error
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}