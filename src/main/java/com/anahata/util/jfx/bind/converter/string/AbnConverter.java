package com.anahata.util.jfx.bind.converter.string;

import com.anahata.util.jfx.bind.converter.Converter;
import com.anahata.util.model.company.Abn;
import org.apache.commons.lang3.StringUtils;

/**
 * Convert an Abn for JavaFX.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class AbnConverter implements Converter<Abn, String> {
    public static final AbnConverter INSTANCE = new AbnConverter();
    
    @Override
    public Abn getAsDomainModelValue(Object node, String string) {
        if (string == null) {
            return null;
        }
        
        return new Abn(string);
    }

    @Override
    public String getAsNodeModelValue(Object node, Abn object) {
        if (object == null) {
            return null;
        }
        
        return object.getDisplayValue();
    }

    @Override
    public String format(String value) {
        if (value == null) {
            return "";
        }
        
        // Don't try to format if it's invalid as it will look strange. Instead, just trim it.
        
        if (!Abn.validate(value)) {
            return value.trim();
        }
        
        String newValue = value.replace(" ", "");
        newValue = StringUtils.trim(StringUtils.substring(newValue, 0, 2) + " "
                + StringUtils.substring(newValue, 2, 5) + " "
                + StringUtils.substring(newValue, 5, 8) + " "
                + StringUtils.substring(newValue, 8));
        return newValue;
    }
}
