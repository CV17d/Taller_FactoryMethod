package com.globaldocs.model;

/**
 * Represents the domain document types supported by GlobalDocs.
 */
public enum DocumentType {
    ELECTRONIC_INVOICE("Factura electrónica"),
    LEGAL_CONTRACT("Contrato legal"),
    FINANCIAL_REPORT("Reporte financiero"),
    DIGITAL_CERTIFICATE("Certificado digital"),
    TAX_DECLARATION("Declaración tributaria");

    private final String displayNameSpanish;

    DocumentType(String displayNameSpanish) {
        this.displayNameSpanish = displayNameSpanish;
    }

    public String getDisplayNameSpanish() {
        return displayNameSpanish;
    }
}

