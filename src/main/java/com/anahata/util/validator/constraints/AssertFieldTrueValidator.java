package com.anahata.util.validator.constraints;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import org.apache.commons.lang3.StringUtils;

/**
 * Validate that two fields are equal.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class AssertFieldTrueValidator implements ConstraintValidator<AssertFieldTrue, Boolean> {
    private AssertFieldTrue constraint;
    
    @Override
    public void initialize(final AssertFieldTrue constraintAnnotation) {
        this.constraint = constraintAnnotation;
    }

    @Override
    public boolean isValid(final Boolean value, ConstraintValidatorContext context) {
        if (value == null || value) {
            return true;
        }
        
        if (!StringUtils.isBlank(constraint.field())) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(constraint.message())
                    .addPropertyNode("#" + constraint.field())
                    .addConstraintViolation();
        }
        
        return false;
    }
}
