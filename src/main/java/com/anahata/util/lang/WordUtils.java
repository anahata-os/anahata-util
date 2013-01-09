package com.anahata.util.lang;

import org.apache.commons.lang3.StringUtils;

/**
 * Utility methods to transform words: camelcasing, etc.
 *
 * @author Pablo Rodriguez Pina (pablo at anahata-it.com)
 */
public class WordUtils {
    
    /**
     * Converts 'fieldNumberOne to 'Field Number One'.
     * @param s the string in camel case form
     * @return the humanised String
     */
    public static String humaniseCamelCase(String s) {
        String[] arr = StringUtils.splitByCharacterTypeCamelCase(s);
        arr[0] = StringUtils.capitalize(arr[0]);
        String ret = StringUtils.join(arr, " ");
        return ret;
    }
}
