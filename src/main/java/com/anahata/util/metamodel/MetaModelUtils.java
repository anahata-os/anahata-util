package com.anahata.util.metamodel;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;

/**
 * General utilities for metamodel processing.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class MetaModelUtils {
    /**
     * Convert an array of metamodel property names into a nested path separated by periods.
     *
     * @param props The properties. Required.
     * @return The property path.
     * @throws NullPointerException If props is null.
     */
    public static String getNestedPropertyName(MetaModelProperty[] props) {
        Validate.notNull(props);
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < props.length; i++) {
            if (i > 0) {
                sb.append('.');
            }

            sb.append(props[i].getName());
        }

        return sb.toString();
    }
}
