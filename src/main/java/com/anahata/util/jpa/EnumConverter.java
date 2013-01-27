package com.anahata.util.jpa;

import org.apache.commons.lang3.Validate;
import org.eclipse.persistence.mappings.DatabaseMapping;
import org.eclipse.persistence.mappings.converters.Converter;
import org.eclipse.persistence.sessions.Session;

/**
 * Map enums with a custom field.
 * 
 * @author Robert Nagajek
 */
public abstract class EnumConverter implements Converter {
    @Override
    public Object convertObjectValueToDataValue(Object objectValue, Session session) {
        if (objectValue == null) {
            return null;
        }
        
        Validate.isInstanceOf(ConvertableEnum.class, objectValue);
        ConvertableEnum enumValue = (ConvertableEnum)objectValue;
        return enumValue.toValue();
    }

    @Override
    public Object convertDataValueToObjectValue(Object dataValue, Session session) {
        if (dataValue == null) {
            return null;
        }
        
        @SuppressWarnings("unchecked")
        Object enumValue = getConvertableEnum().toEnum(dataValue);
        return enumValue;
    }

    @Override
    public boolean isMutable() {
        return false;
    }

    @Override
    public void initialize(DatabaseMapping mapping, Session session) {
    }
    
    /**
     * Implementor must provide the convertable enum. Return any instance.
     * 
     * @return The instance. Can't be null.
     */
    protected abstract ConvertableEnum getConvertableEnum();
}
