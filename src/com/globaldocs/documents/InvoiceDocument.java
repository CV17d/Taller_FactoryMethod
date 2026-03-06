package com.globaldocs.documents;

import com.globaldocs.model.Country;
import com.globaldocs.model.DocumentType;
import com.globaldocs.model.DocumentValidationException;

import java.io.File;

/**
 * Concrete product representing an electronic invoice.
 */
public class InvoiceDocument extends AbstractDocument {

    public InvoiceDocument(Country country, File file) {
        super(DocumentType.ELECTRONIC_INVOICE, country, file);
    }

    @Override
    protected void performCountrySpecificValidation() throws DocumentValidationException {
        Country country = getCountry();
        switch (country) {
            case COLOMBIA:
                // Example rule: invoices for Colombia must be PDFs
                if (!getName().toLowerCase().endsWith(".pdf")) {
                    throw new DocumentValidationException("Colombian invoices must be in PDF format.");
                }
                break;
            case MEXICO:
                // Example: Mexico supports PDF and XML-like formats but we keep it simple
                break;
            case ARGENTINA:
            case CHILE:
                // No additional validation rules for demo
                break;
            default:
                break;
        }
    }

    @Override
    protected void performProcessing() {
        // Simulate invoice processing. In a real system, this could parse and validate fiscal fields.
    }
}

