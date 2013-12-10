package com.anahata.util.lang;

import org.apache.commons.lang3.StringUtils;

/**
 * Utility methods to transform words: camelcasing, etc.
 *
 * @author Pablo Rodriguez Pina (pablo at anahata-it.com)
 */
public class AnahataWordUtils {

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

    /**
     * Converts the provided string to camel case format.
     * <pre>
     * For example :
     *      "JOHN" to "John"
     *      "locality" to "Locality"
     *      "iNteRSTellaR" to "Interstellar"
     * </pre>
     *
     * @param str String which need to be converted.
     * @return Converted string.
     */
    public static String toCamelCase(final String str) {
        if (str == null) {
            return null;
        }
        final StringBuilder ret = new StringBuilder(str.length());
        for (final String word : str.split(" ")) {
            if (!word.isEmpty()) {
                ret.append(word.substring(0, 1).toUpperCase());
                ret.append(word.substring(1).toLowerCase());
            }
            if (!(ret.length() == str.length())) {
                ret.append(" ");
            }
        }
        return ret.toString();
    }
}
