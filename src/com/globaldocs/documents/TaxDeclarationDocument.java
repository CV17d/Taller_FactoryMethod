package com.globaldocs.documents;

import com.globaldocs.model.Country;
import com.globaldocs.model.DocumentType;
import com.globaldocs.model.DocumentValidationException;

import java.io.File;

/**
 * Concrete product representing a tax declaration.
 */
public class TaxDeclarationDocument extends AbstractDocument {

    public TaxDeclarationDocument(Country country, File file) {
        super(DocumentType.TAX_DECLARATION, country, file);
    }

    @Override
    protected void performCountrySpecificValidation() throws DocumentValidationException {
        // Example: Chile requires TXT or CSV for tax declarations in this demo.
        if (getCountry() == Country.CHILE) {
            String lower = getName().toLowerCase();
            if (!(lower.endsWith(".txt") || lower.endsWith(".csv"))) {
                throw new DocumentValidationException("Chilean tax declarations must be in TXT or CSV format.");
            }
        }
    }

    @Override
    protected void performProcessing() {
        // Simulate tax declaration processing.
    }
}

