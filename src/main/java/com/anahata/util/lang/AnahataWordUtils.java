package com.anahata.util.lang;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;

/**
 * Utility methods to transform words: camelcasing, etc.
 *
 * @author Pablo Rodriguez Pina (pablo at anahata-it.com)
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AnahataWordUtils {

    /**
     * Converts 'fieldNumberOne to 'Field Number One'.
     *
     * @param s the string in camel case form
     * @return the humanised String
     */
    public static String humaniseCamelCase(String s) {
        String[] arr = StringUtils.splitByCharacterTypeCamelCase(s);
        arr[0] = StringUtils.capitalize(arr[0]);
        String ret = StringUtils.join(arr, " ");
        return ret;
    }

    /**
     * Capitalize names in a string. This will convert, for example, "JOE BLOGGS" to "Joe Bloggs". Special cases are
     * handled, e.g. "RONALD MCDONALD" becomes "Ronald McDonald", "JOSEPH O'BRIEN' becomes "Joseph O'Brien".
     *
     * @param str The string. Can be null.
     * @return The capitalized string.
     */
    public static String capitalizeNames(String str) {
        if (str == null) {
            return str;
        }

        str = org.apache.commons.lang3.text.WordUtils.capitalizeFully(str);
        str = AnahataStringUtils.capitilizeNext(str, " Mc");
        str = AnahataStringUtils.capitilizeNext(str, " O'");
        return str;
    }
}
