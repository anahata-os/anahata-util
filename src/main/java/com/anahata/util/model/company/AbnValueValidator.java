package com.anahata.util.model.company;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import org.apache.commons.lang3.StringUtils;

/**
 * Validate a complete ABN value, including allowed characters.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class AbnValueValidator implements ConstraintValidator<AbnValue, String> {
    private static final String MSG_ONLY_NUMBERS_SPACES = "The ABN can only contain numbers and spaces";
    
    private static final String MSG_11_DIGITS = "The ABN must be 11 digits in length";
    
    @Override
    public void initialize(AbnValue constraintAnnotation) {
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (StringUtils.isBlank(value)) {
            return true;
        }
        
        String message = AbnValueValidator.validateAllowedCharacters(value);
        
        if (message == null) {
            final int length = value.replace(" ", "").length();
            
            if (length > 11) {
                message = MSG_11_DIGITS;
            }
        }
        
        if (message != null) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(message).addConstraintViolation();
            return false;
        }
        
        if (!com.anahata.util.model.company.Abn.validate(value)) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Validate allowed characters. Can be used to limit keystrokes.
     * 
     * @param value The value to validate.
     * @return The validation message if there is an invalid value in the arg, or null if it's OK.
     */
    public static String validateAllowedCharacters(String value) {
        if (StringUtils.isBlank(value)) {
            return null;
        }
        
        if (!StringUtils.containsOnly(value, " 0123456789")) {
            return MSG_ONLY_NUMBERS_SPACES;
        }
        
        return null;
    }
}
