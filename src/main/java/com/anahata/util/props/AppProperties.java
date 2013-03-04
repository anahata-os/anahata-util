package com.anahata.util.props;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import org.apache.commons.lang3.Validate;

/**
 * Enhances properties access.
 * 
 * @author Robert Nagajek
 */
public class AppProperties {
    private Properties props;
    
    public AppProperties(Properties props) {
        Validate.notNull(props);
        this.props = props;
    }
    
    /**
     * Get a required String property.
     * 
     * @param key The property key.
     * @return The property value.
     * @throws NullPointerException If key is null.
     * @throws IllegalArgumentException If the property is not found.
     */
    public String getString(String key) {
        Validate.notNull(key);
        String result = props.getProperty(key);
        Validate.isTrue(result != null, "Property not found: %s", key);
        return result;
    }
    
    /**
     * Get a required Integer property.
     * 
     * @param key The property key.
     * @return The property value.
     * @throws NullPointerException If key is null.
     * @throws IllegalArgumentException If the property is not found.
     * @throws NumberFormatException If the value of the property is not an integer.
     */
    public Integer getInteger(String key) {
        String value = getString(key);
        return Integer.valueOf(value);
    }
    
    /**
     * Get a required Long property.
     * 
     * @param key The property key.
     * @return The property value.
     * @throws NullPointerException If key is null.
     * @throws IllegalArgumentException If the property is not found.
     * @throws NumberFormatException If the value of the property is not a long.
     */
    public Long getLong(String key) {
        String value = getString(key);
        return Long.valueOf(value);
    }
    
    /**
     * Get a required Double property.
     * 
     * @param key The property key.
     * @return The property value.
     * @throws NullPointerException If key is null.
     * @throws IllegalArgumentException If the property is not found.
     * @throws NumberFormatException If the value of the property is not a double.
     */
    public Double getDouble(String key) {
        String value = getString(key);
        return Double.valueOf(value);
    }
    
    /**
     * Get a required Date property.
     * 
     * @param key The property key.
     * @param format The date format to parse.
     * @return The property value.
     * @throws NullPointerException If any param is null.
     * @throws IllegalArgumentException If the property is not found.
     * @throws RuntimeException If the date cannot be parsed (wraps ParseException).
     */
    public Date getDate(String key, String format) {
        Validate.notNull(format);
        String value = getString(key);
        
        try {
            return new SimpleDateFormat(format).parse(value);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
    
    /**
     * Get a required boolean value.
     * 
     * @param key The property key. Required.
     * @return The boolean value.
     * @throws NullPointerException If any param is null.
     */
    public boolean getBoolean(String key) {
        String value = getString(key);
        return Boolean.valueOf(value);
    }
}
