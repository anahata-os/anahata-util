package com.anahata.util.lang;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;
/**
 * String utility classes that provide additional functionality to the Apache Commons lang3 StringUtils class.
 * 
 * @author Robert Nagajek
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class AnahataStringUtils {
    /**
     * Find a string within a string a remove it, case insensitive. Handles null values.
     * 
     * @param str The string to search.
     * @param remove The string to remove.
     * @return The updated string.
     */
    public static String removeIgnoreCase(String str, String remove) {
        int index = StringUtils.indexOfIgnoreCase(str, remove);
        
        if (index < 0) {
            return str;
        }
        
        return str.substring(0, index) + str.substring(index + remove.length());
    }
}
