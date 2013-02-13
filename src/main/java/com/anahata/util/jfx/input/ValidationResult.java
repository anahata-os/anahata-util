package com.anahata.util.jfx.input;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

/**
 * Result of an input validation.
 *
 * @author Pablo Rodriguez
 * @author Robert Nagajek
 */
@AllArgsConstructor
@Getter
@ToString
public class ValidationResult {
    /**
     * Default valid result.
     */
    public static final ValidationResult VALID = new ValidationResult();

    /**
     * Input is valid or not.
     */
    private final boolean valid;

    /**
     * Message if the input is invalid
     */
    private final String message;

    /**
     * Whether the text should be input that was validated should be displayed at all.
     */
    private final boolean allowDisplay;
    
    /**
     * Validation level.
     */
    private final ValidationLevel level;
    
    /**
     * Default Constructor for valid inputs.
     */
    public ValidationResult() {
        valid = true;
        message = null;
        allowDisplay = true;
        level = null;
    }

    /**
     * Default constructor for invalid inputs.
     *
     * @param level        the validation level
     * @param message      the reason
     * @param allowDisplay should the input that was being validated be displayed at all.
     */
    public ValidationResult(ValidationLevel level, String message, boolean allowDisplay) {
        this.valid = false;
        this.message = message;
        this.allowDisplay = allowDisplay;
        this.level = level;
    }
    
    /**
     * Create a new validation result at error level, with allowDisplay == true.
     * 
     * @param message The message. Required.
     * @return The validation result.
     */
    public static ValidationResult error(String message) {
        return new ValidationResult(ValidationLevel.ERROR, message, true);
    }
    
    /**
     * Create a new validation result at warn level, with allowDisplay == true.
     * 
     * @param message The message. Required.
     * @return The validation result.
     */
    public static ValidationResult warn(String message) {
        return new ValidationResult(ValidationLevel.WARN, message, true);
    }
    
    /**
     * Create a new validation result at info level, with allowDisplay == true.
     * 
     * @param message The message. Required.
     * @return The validation result.
     */
    public static ValidationResult info(String message) {
        return new ValidationResult(ValidationLevel.INFO, message, true);
    }
}
