package com.anahata.util.validation;

import java.util.Set;
import javax.validation.ConstraintViolation;
import javax.validation.Validator;
import javax.validation.groups.Default;
import org.apache.commons.lang3.Validate;

/**
 * Helpers for validating beans.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class ValidationUtils {
    private static final Class<?>[] DEFAULT_VALIDATION_GROUP = {Default.class};

    /**
     * Get the currently active validation groups for a bean. Standard beans will only return Default, beans
     * implementing ConditionalValidation can return different values depending on the state of the object.
     *
     * @param bean The bean. Can be null.
     * @return The validation groups. Can be null.
     */
    public static Class<?>[] getValidationGroups(Object bean) {
        if (bean == null) {
            return null;
        }

        if (!(bean instanceof ConditionalValidation)) {
            return DEFAULT_VALIDATION_GROUP;
        }

        ConditionalValidation cv = (ConditionalValidation)bean;
        return cv.getValidationGroups();
    }
    
    /**
     * Validate an object, handling an instance of ConditionalValidation to use conditional validation groups.
     * 
     * @param <T>       The object type.
     * @param validator The validator. Required.
     * @param object    The object to validate.
     * @return The validation result.
     * @throws NullPointerException If validator is null.
     */
    public static <T> Set<ConstraintViolation<T>> validate(Validator validator, T object) {
        Validate.notNull(validator);
        return validator.validate(object, getValidationGroups(object));
    }
}
