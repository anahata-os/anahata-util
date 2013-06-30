package com.anahata.util.jfx.bind.converter.string;

import com.anahata.util.jfx.bind.converter.Converter;
import com.anahata.util.model.company.AbnSearchResultImpl.EntityStatus;

/**
 * Convert an EntityStatus for JavaFX.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class EntityStatusConverter implements Converter<EntityStatus, String> {
    public static final EntityStatusConverter INSTANCE = new EntityStatusConverter();
    
    @Override
    public EntityStatus getAsDomainModelValue(Object node, String domainModelValue) {
        if (domainModelValue == null) {
            return null;
        }
        
        return EntityStatus.valueOf(domainModelValue);
    }

    @Override
    public String getAsNodeModelValue(Object node, EntityStatus nodeModelValue) {
        if (nodeModelValue == null) {
            return null;
        }
        
        return nodeModelValue.name();
    }

    @Override
    public String format(String value) {
        return value;
    }
}
