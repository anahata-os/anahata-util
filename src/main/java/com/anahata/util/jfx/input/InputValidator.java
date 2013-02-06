/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.jfx.input;

/**
 * Interfaces for validating input fields.
 * 
 * @author pablo
 */
public interface InputValidator {
   
    /**
     * Validates that the entire content of an input field.
     * 
     * @param text the text to validate
     * @return the result of the validation.
     */
    public InputValidationResult validate(String text);
    
    /**
     * Validates that a given keystroke is valid
     * 
     * @param c the character typed
     * @return the result of the validation.
     */
    public InputValidationResult validateKeyTyped(char c);

}
