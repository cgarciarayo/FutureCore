package com.empresa.backend.exceptions;

/**
 * Se lanza cuando se incumple una regla de negocio.
 */
public class BusinessException extends RuntimeException {

    /**
     * Constructor con mensaje de error.
     *
     * @param message mensaje de error
     */
    public BusinessException(String message) {
        super(message);
    }
}