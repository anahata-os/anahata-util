package com.anahata.util.html;

import org.apache.commons.lang3.Validate;

/**
 * Build CSS styles.
 * 
 * @author Robert Nagajek
 */
public final class StyleBuilder {
    private StringBuilder sb = new StringBuilder();
    
    public StyleBuilder() {
        sb = new StringBuilder();
    }
    
    public StyleBuilder(String currentStyle) {
        Validate.notNull(currentStyle);
        sb = new StringBuilder(currentStyle);
    }
    
    public StyleBuilder style(String style, String value) {
        Validate.notNull(style);
        
        if (value != null) {
            sb.append(style);
            sb.append(": ");
            sb.append(value);
            sb.append(";");
        }
        
        return this;
    }
    
    public StyleBuilder stylePx(String style, Integer value) {
        Validate.notNull(style);
        
        if (value != null) {
            sb.append(style);
            sb.append(": ");
            sb.append(value);
            sb.append("px;");
        }
        
        return this;
    }
    
    public String build() {
        return sb.toString();
    }
}
