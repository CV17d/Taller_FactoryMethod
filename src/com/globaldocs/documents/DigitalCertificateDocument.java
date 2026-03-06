package com.globaldocs.documents;

import com.globaldocs.model.Country;
import com.globaldocs.model.DocumentType;
import com.globaldocs.model.DocumentValidationException;

import java.io.File;

/**
 * Concrete product representing a digital certificate.
 */
public class DigitalCertificateDocument extends AbstractDocument {

    public DigitalCertificateDocument(Country country, File file) {
        super(DocumentType.DIGITAL_CERTIFICATE, country, file);
    }

    @Override
    protected void performCountrySpecificValidation() throws DocumentValidationException {
        // For demo purposes, check nothing more than the base validation.
    }

    @Override
    protected void performProcessing() {
        // Simulate certificate validation (e.g., expiration, issuer).
    }
}

