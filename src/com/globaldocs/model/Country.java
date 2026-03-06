package com.globaldocs.model;

/**
 * Represents supported countries for GlobalDocs processing.
 */
public enum Country {
    COLOMBIA("Colombia"),
    MEXICO("México"),
    ARGENTINA("Argentina"),
    CHILE("Chile");

    private final String displayNameSpanish;

    Country(String displayNameSpanish) {
        this.displayNameSpanish = displayNameSpanish;
    }

    public String getDisplayNameSpanish() {
        return displayNameSpanish;
    }
}

