package com.globaldocs.model;

/**
 * Exception thrown when a document does not pass validation.
 */
public class DocumentValidationException extends Exception {
    public DocumentValidationException(String message) {
        super(message);
    }

    public DocumentValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}

