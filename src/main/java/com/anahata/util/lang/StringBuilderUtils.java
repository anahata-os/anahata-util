package com.anahata.util.lang;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.apache.commons.lang3.StringUtils;

/**
 * Utils for adding text to a StringBuilder.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class StringBuilderUtils {
    /**
     * Append a list of strings using the given separator. Only non-null values are appended. The separator will also
     * prepend the first string value if the existing StringBuilder is not empty.
     * 
     * @param sb        The StringBuilder. Required.
     * @param prefix    The value to prepend if the StringBuilder is not empty.
     * @param separator The separator. Required.
     * @param values    The values to add.
     * @throws NullPointerException If sb or separator are null.
     */
    public static void append(@NonNull StringBuilder sb, @NonNull String prefix, @NonNull String separator,
            String... values) {
        if (values != null) {
            boolean first = true;
            
            for (String value : values) {
                if (value != null) {
                    if (sb.length() > 0) {
                        if (first) {
                            sb.append(prefix);
                            first = false;
                        } else {
                            sb.append(separator);
                        }
                    }
                    
                    sb.append(value);
                }
            }
        }
    }
    
    /**
     * Append a list of strings using the given separator. Only non-blank values are appended (not null, an empty
     * string or a blank string). The separator will also prepend the first string value if the existing StringBuilder
     * is not empty.
     * 
     * @param sb        The StringBuilder. Required.
     * @param prefix    The value to prepend if the StringBuilder is not empty.
     * @param separator The separator. Required.
     * @param values    The values to add.
     * @throws NullPointerException If sb or separator are null.
     */
    public static void appendNotBlank(@NonNull StringBuilder sb, @NonNull String prefix, @NonNull String separator,
            String... values) {
        if (values != null) {
            boolean first = true;
            
            for (String value : values) {
                if (StringUtils.isNotBlank(value)) {
                    if (sb.length() > 0) {
                        if (first) {
                            sb.append(prefix);
                            first = false;
                        } else {
                            sb.append(separator);
                        }
                    }
                    
                    sb.append(value);
                }
            }
        }
    }
}
