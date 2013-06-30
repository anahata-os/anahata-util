package com.anahata.util.model.financial;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * Validate a Money amount. This is a cross-field validator that will check that the amount value's scale is within
 * what is allowed for the currency.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class MoneyAmountValidator implements ConstraintValidator<MoneyAmount, Money> {
    // TODO change wording as some currencies us a comma
    private static final String MSG_INVALID_DIGITS = "The currency value can only have a maximum of %d digits after the decimal place";
    
    @Override
    public void initialize(MoneyAmount constraintAnnotation) {
    }

    @Override
    public boolean isValid(Money value, ConstraintValidatorContext context) {
        if (value == null || value.getRawAmount() == null || value.getCurrency() == null) {
            return true;
        }
        
        if (value.getRawAmount().scale() > value.getCurrency().getDefaultFractionDigits()) {
            final String message = String.format(MSG_INVALID_DIGITS, value.getCurrency().getDefaultFractionDigits());
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(message)
                    .addNode("amount")
                    .addConstraintViolation();
            return false;
        }
        
        return true;
    }
}
