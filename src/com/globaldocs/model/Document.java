package com.globaldocs.model;

import java.io.File;

/**
 * Base abstraction for any document processed by GlobalDocs.
 */
public interface Document {

    String getName();

    DocumentType getType();

    Country getCountry();

    File getFile();

    /**
     * Validates document according to base and country-specific rules.
     */
    void validate() throws DocumentValidationException;

    /**
     * Executes the processing logic for the document.
     */
    void process() throws DocumentProcessingException;
}

