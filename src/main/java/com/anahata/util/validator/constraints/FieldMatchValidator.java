package com.anahata.util.validator.constraints;

import java.lang.reflect.InvocationTargetException;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang3.ObjectUtils;

/**
 * Validate that two fields are equal.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class FieldMatchValidator implements ConstraintValidator<FieldMatch, Object> {
    private String firstFieldName;
    
    private String secondFieldName;
    
    @Override
    public void initialize(final FieldMatch constraintAnnotation) {
        firstFieldName = constraintAnnotation.first();
        secondFieldName = constraintAnnotation.second();
    }

    @Override
    public boolean isValid(final Object value, ConstraintValidatorContext context) {
        try {
            final Object firstObj = PropertyUtils.getProperty(value, firstFieldName);
            final Object secondObj = PropertyUtils.getProperty(value, secondFieldName);
            return ObjectUtils.equals(firstObj, secondObj);
        } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            // Ignore
        }
        
        return true;
    }
}
