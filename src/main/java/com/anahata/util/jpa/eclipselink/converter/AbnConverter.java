package com.anahata.util.jpa.eclipselink.converter;

import com.anahata.util.model.company.Abn;
import org.apache.commons.lang3.Validate;
import org.eclipse.persistence.mappings.DatabaseMapping;
import org.eclipse.persistence.mappings.converters.Converter;
import org.eclipse.persistence.sessions.Session;

/**
 * Convert an ABN to/from the database.
 * 
 * @author Robert Nagajek
 */
public class AbnConverter implements Converter {
    @Override
    public void initialize(DatabaseMapping mapping, Session session) {
    }
    
    @Override
    public Object convertObjectValueToDataValue(Object objectValue, Session session) {
        if (objectValue == null) {
            return null;
        }
        
        Validate.isInstanceOf(Abn.class, objectValue);
        return ((Abn)objectValue).getValue();
    }
    
    @Override
    public Object convertDataValueToObjectValue(Object dataValue, Session session) {
        return dataValue == null ? null : new Abn((String)dataValue);
    }
    
    @Override
    public boolean isMutable() {
        return false;
    }
}
