package com.anahata.util.validation;

import com.anahata.util.cdi.Cdi;
import java.util.Iterator;
import java.util.Set;
import javax.validation.ConstraintViolation;
import javax.validation.Path.Node;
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
     * Get the property name from a constraint violation that is for the root bean being validated. This will ignore any
     * nested validations through
     *
     * @Valid, and if there are root bean validations on methods using the Anahata
     * @AssertTrue annotations, it will handle those with the correct property name.
     *
     * @param cv The constraint violation. Required.
     * @return The property name, or null if it doesn't apply to the root level bean.
     * @throws NullPointerException If cv is null.
     */
    public static String getValidationPropertyName(ConstraintViolation cv) {
        Validate.notNull(cv);
        final Iterator<Node> pathIter = cv.getPropertyPath().iterator();
        String propertyName = pathIter.next().getName();

        // A nested property is for a method invocation. If the root and leaf don't match, it is nested via @Valid and
        // we want to report the top level property name.

        if (pathIter.hasNext() && cv.getRootBeanClass().equals(cv.getLeafBean().getClass())) {
            propertyName = pathIter.next().getName();
        }

        return propertyName;
    }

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
