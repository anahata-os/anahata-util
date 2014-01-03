package com.anahata.util.lang;

/**
 * Extension to common lang EnumUtils.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class AnahataEnumUtils {
    /**
     * Checks if a given value exists amongst a list of options.
     *
     * @param value   the value
     * @param options the options
     * @return true if value is one of options.
     */
    public static<T extends Enum> boolean in(T value, T... options) {
        for (T object : options) {
            if (value == object) {
                return true;
            }
        }
        
        return false;
    }
}
