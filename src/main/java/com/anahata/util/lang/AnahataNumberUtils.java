package com.anahata.util.lang;

import java.math.BigDecimal;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;

/**
 * Number utilities.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class AnahataNumberUtils {
    /**
     * Determine if a value can be assigned to a given Number instance.
     * 
     * @param numClass The Number class.
     * @param value    The value.
     * @return true if the value could be assigned to the Number, false if not. A null value returns true.
     */
    public static boolean isAssignableToNumber(Class<? extends Number> numClass, String value) {
        Validate.notNull(numClass);
        
        if (value == null) {
            return true;
        }
        
        try {
            if (Integer.class.isAssignableFrom(numClass)) {
                Integer.valueOf(value);
            } else if (Long.class.isAssignableFrom(numClass)) {
                Long.valueOf(value);
            } else if (Float.class.isAssignableFrom(numClass)) {
                Float.valueOf(value);
            } else if (Double.class.isAssignableFrom(numClass)) {
                Double.valueOf(value);
            } else if (BigDecimal.class.isAssignableFrom(numClass)) {
                BigDecimal val = new BigDecimal(value);
            } else {
                throw new IllegalArgumentException("Unknown class type: " + numClass.getName());
            }
            
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
