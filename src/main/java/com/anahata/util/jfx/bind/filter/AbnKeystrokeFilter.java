package com.anahata.util.jfx.bind.filter;

import com.anahata.util.model.company.AbnValueValidator;

/**
 * Filter keystrokes for an ABN value.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class AbnKeystrokeFilter implements KeystrokeFilter {
    public static final AbnKeystrokeFilter INSTANCE = new AbnKeystrokeFilter();
    
    @Override
    public String filterKeystrokes(String value) {
        return AbnValueValidator.validateAllowedCharacters(value);
    }
}
