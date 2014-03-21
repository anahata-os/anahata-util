package com.anahata.util.validator.constraints;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import org.apache.commons.lang3.StringUtils;

/**
 * Validates that a method returns false or a field is false.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class AssertFieldFalseValidator implements ConstraintValidator<AssertFieldFalse, Boolean> {
    private AssertFieldFalse constraint;

    @Override
    public void initialize(final AssertFieldFalse constraintAnnotation) {
        this.constraint = constraintAnnotation;
    }

    @Override
    public boolean isValid(final Boolean value, ConstraintValidatorContext context) {
        if (value == null || !value) {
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
