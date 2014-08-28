package com.anahata.util.collections;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AnahataSetUtils {
    /**
     * Create a set from values.
     * 
     * @param <T> The type.
     * @param values The values. Can be null.
     * @return The set. Never null, will be an empty set if null is passed in.
     */
    public static <T> Set<T> asSet(T... values) {
        if (values == null) {
            return new HashSet<>(0);
        }
        
        Set<T> set = new HashSet<>(values.length);
        set.addAll(Arrays.asList(values));
        return set;
    }
}
