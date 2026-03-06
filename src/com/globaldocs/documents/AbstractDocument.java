package com.globaldocs.documents;

import com.globaldocs.model.Country;
import com.globaldocs.model.Document;
import com.globaldocs.model.DocumentProcessingException;
import com.globaldocs.model.DocumentType;
import com.globaldocs.model.DocumentValidationException;
import com.globaldocs.model.SupportedFormat;

import java.io.File;

/**
 * Base implementation for all document types.
 */
public abstract class AbstractDocument implements Document {

    private final String name;
    private final DocumentType type;
    private final Country country;
    private final File file;

    protected AbstractDocument(DocumentType type, Country country, File file) {
        this.type = type;
        this.country = country;
        this.file = file;
        this.name = file.getName();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public DocumentType getType() {
        return type;
    }

    @Override
    public Country getCountry() {
        return country;
    }

    @Override
    public File getFile() {
        return file;
    }

    @Override
    public void validate() throws DocumentValidationException {
        if (file == null) {
            throw new DocumentValidationException("File is null.");
        }
        if (!file.exists() || !file.isFile()) {
            throw new DocumentValidationException("File does not exist or is not a regular file.");
        }
        if (!SupportedFormat.isSupported(file.getName())) {
            throw new DocumentValidationException("File format is not supported.");
        }
        if (file.length() == 0L) {
            // Simple heuristic to simulate corrupted file
            throw new DocumentValidationException("File appears to be corrupted (zero length).");
        }
        performCountrySpecificValidation();
    }

    @Override
    public void process() throws DocumentProcessingException {
        try {
            performProcessing();
        } catch (Exception ex) {
            throw new DocumentProcessingException("Unexpected error while processing document.", ex);
        }
    }

    /**
     * Hook for country-specific validation rules.
     */
    protected abstract void performCountrySpecificValidation() throws DocumentValidationException;

    /**
     * Hook for concrete processing behavior.
     */
    protected abstract void performProcessing() throws Exception;
}

