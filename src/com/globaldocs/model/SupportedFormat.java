package com.globaldocs.model;

/**
 * Supported file formats/extensions for GlobalDocs documents.
 */
public enum SupportedFormat {
    PDF(".pdf"),
    DOC(".doc"),
    DOCX(".docx"),
    MARKDOWN(".md"),
    CSV(".csv"),
    TXT(".txt"),
    XLSX(".xlsx");

    private final String extension;

    SupportedFormat(String extension) {
        this.extension = extension;
    }

    public String getExtension() {
        return extension;
    }

    public static boolean isSupported(String filename) {
        String lower = filename.toLowerCase();
        for (SupportedFormat format : values()) {
            if (lower.endsWith(format.extension)) {
                return true;
            }
        }
        return false;
    }
}

