package com.globaldocs.factory;

import com.globaldocs.documents.ContractDocument;
import com.globaldocs.documents.DigitalCertificateDocument;
import com.globaldocs.documents.FinancialReportDocument;
import com.globaldocs.documents.InvoiceDocument;
import com.globaldocs.documents.TaxDeclarationDocument;
import com.globaldocs.model.Country;
import com.globaldocs.model.Document;
import com.globaldocs.model.DocumentType;
import com.globaldocs.model.DocumentValidationException;

import java.io.File;

/**
 * Concrete creator for Colombia.
 */
public class ColombiaDocumentFactory extends DocumentFactory {

    public ColombiaDocumentFactory() {
        super(Country.COLOMBIA);
    }

    @Override
    public Document createDocument(DocumentType type, File file) throws DocumentValidationException {
        if (type == null) {
            throw new DocumentValidationException("Document type cannot be null.");
        }
        switch (type) {
            case ELECTRONIC_INVOICE:
                return new InvoiceDocument(getCountry(), file);
            case LEGAL_CONTRACT:
                return new ContractDocument(getCountry(), file);
            case FINANCIAL_REPORT:
                return new FinancialReportDocument(getCountry(), file);
            case DIGITAL_CERTIFICATE:
                return new DigitalCertificateDocument(getCountry(), file);
            case TAX_DECLARATION:
                return new TaxDeclarationDocument(getCountry(), file);
            default:
                throw new DocumentValidationException("Unsupported document type for Colombia.");
        }
    }
}

