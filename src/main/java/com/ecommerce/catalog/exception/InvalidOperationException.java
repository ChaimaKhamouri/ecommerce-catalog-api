package com.ecommerce.catalog.exception;

/**
 * Exception levée lorsqu'une opération invalide est tentée.
 */
public class InvalidOperationException extends RuntimeException {

    public InvalidOperationException(String message) {
        super(message);
    }

    public InvalidOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}

