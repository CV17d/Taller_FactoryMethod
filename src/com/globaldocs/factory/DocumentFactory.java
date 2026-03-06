package com.globaldocs.factory;

import com.globaldocs.model.Country;
import com.globaldocs.model.Document;
import com.globaldocs.model.DocumentType;
import com.globaldocs.model.DocumentValidationException;

import java.io.File;

/**
 * Creator in the Factory Method pattern.
 * Country-specific factories will decide which concrete document to instantiate.
 */
public abstract class DocumentFactory {

    private final Country country;

    protected DocumentFactory(Country country) {
        this.country = country;
    }

    public Country getCountry() {
        return country;
    }

    /**
     * Factory method that creates a concrete document instance.
     */
    public abstract Document createDocument(DocumentType type, File file) throws DocumentValidationException;
}

