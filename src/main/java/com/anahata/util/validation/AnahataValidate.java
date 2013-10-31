package com.anahata.util.validation;

import java.util.Arrays;

/**
 * Extension of apache commons Validate class.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class AnahataValidate {
    /**
     * Checks that a given enum value is within a set of values..
     *
     * @param <T>    the type of the enum
     * @param value  the value being evaluated
     * @param values the values
     */
    public static <T extends Enum> void in(T value, T... values) {
        for (T t : values) {
            if (t == value) {
                return;
            }
        }
        throw new IllegalArgumentException(value + " is not one of " + Arrays.toString(values));
    }
}
