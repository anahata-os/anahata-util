/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.jfx.input;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

/**
 * Result of an input validation.
 * 
 * @author pablo
 */
@AllArgsConstructor
@Getter
@ToString
public class InputValidationResult  {
    
    /**
     * Default valid result.
     */
    public static final InputValidationResult VALID = new InputValidationResult();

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
     * Default Constructor for valid inputs.
     */
    public InputValidationResult() {
        valid = true;
        message = null;
        allowDisplay = true;
    }
    
    

    /**
     * Default constructor for invalid inputs.
     * 
     * @param message the reason
     * @param allowDisplay  should the input that was being validated be displayed at all.
     */
    public InputValidationResult(String message, boolean allowDisplay) {
        this.valid = false;
        this.message = message;
        this.allowDisplay = allowDisplay;
    }
    
    
    
}
