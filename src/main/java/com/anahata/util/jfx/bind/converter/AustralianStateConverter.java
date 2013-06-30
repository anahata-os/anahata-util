package com.anahata.util.jfx.bind.converter;

import com.anahata.util.model.location.AustralianState;

/**
 * Convert a State for JavaFX.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class AustralianStateConverter implements Converter<String, AustralianState> {
    public static final AustralianStateConverter INSTANCE = new AustralianStateConverter();
    
    @Override
    public String getAsDomainModelValue(Object node, AustralianState nodeModelValue) {
        if (nodeModelValue == null) {
            return null;
        }
        
        return nodeModelValue.name();
    }

    @Override
    public AustralianState getAsNodeModelValue(Object node, String domainModelValue) {
        if (domainModelValue == null) {
            return null;
        }
        
        return AustralianState.valueOf(domainModelValue);
    }

    @Override
    public String format(String value) {
        return value;
    }
}
