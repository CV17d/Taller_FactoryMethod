package com.globaldocs.model;

/**
 * Exception thrown when there is an error during document processing.
 */
public class DocumentProcessingException extends Exception {
    public DocumentProcessingException(String message) {
        super(message);
    }

    public DocumentProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}

