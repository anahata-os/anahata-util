package com.anahata.util.validation;

import javax.validation.groups.Default;

/**
 * Allows classes using bean validation to implement a conditional validation method that can be queried for which
 * groups are currently active for validation.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public interface ConditionalValidation {
    /**
     * Default validation class.
     */
    public static final Class<?>[] DEFAULT = new Class<?>[]{Default.class};

    /**
     * Get the currently active validation groups for bean validation.
     *
     * @return The validation groups.
     */
    public Class<?>[] getValidationGroups();
}
