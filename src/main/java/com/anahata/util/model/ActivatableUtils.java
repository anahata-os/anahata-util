package com.anahata.util.model;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Utilities for Activatable classes.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ActivatableUtils {
    /**
     * Determine if the given object is active. This is true if the object is null, implements Activatable and
     * isActive() == true, or doesn't implement Activatable.
     *
     * @param object The object to check. Can be null.
     * @return true if active, false if not.
     */
    public static boolean isActive(Object object) {
        if (object == null) {
            return true;
        }

        if (object instanceof Activatable) {
            Activatable activatable = (Activatable)object;

            if (!activatable.isActive()) {
                return false;
            }
        }

        return true;
    }
    
    /**
     * Check if a given object is an Activatable and inactive.
     *
     * @param object The object to check. Can be null.
     * @return true if inactive, false if null or active.
     */
    public static boolean isInactive(Object object) {
        if (object == null) {
            return false;
        }

        if (object instanceof Activatable) {
            Activatable activatable = (Activatable)object;

            if (!activatable.isActive()) {
                return true;
            }
        }

        return false;
    }
}
