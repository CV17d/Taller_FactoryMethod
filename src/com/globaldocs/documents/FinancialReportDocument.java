package com.globaldocs.documents;

import com.globaldocs.model.Country;
import com.globaldocs.model.DocumentType;
import com.globaldocs.model.DocumentValidationException;

import java.io.File;

/**
 * Concrete product representing a financial report.
 */
public class FinancialReportDocument extends AbstractDocument {

    public FinancialReportDocument(Country country, File file) {
        super(DocumentType.FINANCIAL_REPORT, country, file);
    }

    @Override
    protected void performCountrySpecificValidation() throws DocumentValidationException {
        // Example: Argentina requires CSV or XLSX for financial reports.
        if (getCountry() == Country.ARGENTINA) {
            String lower = getName().toLowerCase();
            if (!(lower.endsWith(".csv") || lower.endsWith(".xlsx"))) {
                throw new DocumentValidationException("Argentinian financial reports must be in CSV or XLSX format.");
            }
        }
    }

    @Override
    protected void performProcessing() {
        // Simulate financial report processing, e.g., aggregations or validations.
    }
}

