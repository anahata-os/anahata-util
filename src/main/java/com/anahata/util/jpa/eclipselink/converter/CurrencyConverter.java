package com.anahata.util.jpa.eclipselink.converter;

import java.util.Currency;
import org.eclipse.persistence.mappings.DatabaseMapping;
import org.eclipse.persistence.mappings.converters.Converter;
import org.eclipse.persistence.sessions.Session;

/**
 * Store Currency values for JPA.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class CurrencyConverter implements Converter {
    @Override
    public void initialize(DatabaseMapping mapping, Session session) {
    }

    @Override
    public Object convertObjectValueToDataValue(Object objectValue, Session session) {
        if (objectValue == null) {
            return null;
        }

        Currency currency = (Currency)objectValue;
        return currency.getCurrencyCode();
    }

    @Override
    public Object convertDataValueToObjectValue(Object dataValue, Session session) {
        if (dataValue == null) {
            return null;
        }
        String currencyCode = (String)dataValue;
        try {
            return Currency.getInstance(currencyCode);
        } catch (Exception e) {
            throw new IllegalArgumentException("Exception converting currency with code '" + currencyCode + "'", e);
        }
    }

    @Override
    public boolean isMutable() {
        return false;
    }
}
