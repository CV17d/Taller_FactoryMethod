package com.globaldocs.documents;

import com.globaldocs.model.Country;
import com.globaldocs.model.DocumentType;
import com.globaldocs.model.DocumentValidationException;

import java.io.File;

/**
 * Concrete product representing a legal contract.
 */
public class ContractDocument extends AbstractDocument {

    public ContractDocument(Country country, File file) {
        super(DocumentType.LEGAL_CONTRACT, country, file);
    }

    @Override
    protected void performCountrySpecificValidation() throws DocumentValidationException {
        Country country = getCountry();
        // Example of simple text-based rule depending on country
        if (country == Country.MEXICO && !(getName().toLowerCase().endsWith(".doc")
                || getName().toLowerCase().endsWith(".docx"))) {
            throw new DocumentValidationException("Mexican legal contracts must be in DOC or DOCX format.");
        }
    }

    @Override
    protected void performProcessing() {
        // Simulate contract processing, e.g., search for required clauses.
    }
}

