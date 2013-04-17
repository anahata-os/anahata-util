package com.anahata.util.props;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

/**
 * Provides structured access to properties.
 *
 * @author Robert Nagajek
 */
@Slf4j
public class StructuredProperties {
    /**
     * The source data.
     */
    @Getter
    private Properties properties;
    
    @Getter
    private String preffix;

    /**
     * Constructor using java util properties.
     *
     * @param props The properties file to wrap. Required.
     * @throws NullPointerException If props is null.
     */
    public StructuredProperties(Properties props) {
        this(props, null);
    }
    
    /**
     * Constructor using java util properties.
     *
     * @param props The properties file to wrap. Required.
     * @param prefix the prefix property names must have
     * @throws NullPointerException If props is null.
     */
    public StructuredProperties(Properties props, String prefix) {
        Validate.notNull(props);
        if (StringUtils.isEmpty(prefix)) {
            this.preffix = "";
        } else {
            this.preffix = prefix + ".";
        }
        this.properties = props;
    }

    /**
     * Get a required String property.
     *
     * @param key The property key.
     * @return The property value.
     * @throws NullPointerException     If key is null.
     * @throws IllegalArgumentException If the property is not found.
     */
    public String getString(String key) {
        Validate.notNull(key);
        String result = getProperty(key);
        Validate.isTrue(result != null, "Property not found: %s", key);
        return result;
    }

    /**
     * Get a required Integer property.
     *
     * @param key The property key.
     * @return The property value.
     * @throws NullPointerException     If key is null.
     * @throws IllegalArgumentException If the property is not found.
     * @throws NumberFormatException    If the value of the property is not an integer.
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
     * @throws NullPointerException     If key is null.
     * @throws IllegalArgumentException If the property is not found.
     * @throws NumberFormatException    If the value of the property is not a long.
     */
    public Long getLong(String key) {
        String value = getString(key);
        return Long.valueOf(value);
    }
    
    /**
     * Get a required Enum property.
     * 
     * @param <T> The enum type.
     * @param enumType The enum class.
     * @param key The property key.
     * @return The property value.
     * @throws NullPointerException     If enumType or key are null.
     * @throws IllegalArgumentException If the property is not found, or the value is not an enum value.
     */
    public <T extends Enum<T>> T getEnum(Class<T> enumType, String key) {
        Validate.notNull(enumType);
        String value = getString(key);
        return Enum.valueOf(enumType, value);
    }
    
    /**
     * Get a required Double property.
     *
     * @param key The property key.
     * @return The property value.
     * @throws NullPointerException     If key is null.
     * @throws IllegalArgumentException If the property is not found.
     * @throws NumberFormatException    If the value of the property is not a double.
     */
    public Double getDouble(String key) {
        String value = getString(key);
        return Double.valueOf(value);
    }

    /**
     * Get a required Date property.
     *
     * @param key    The property key.
     * @param format The date format to parse.
     * @return The property value.
     * @throws NullPointerException     If any param is null.
     * @throws IllegalArgumentException If the property is not found.
     * @throws RuntimeException         If the date cannot be parsed (wraps ParseException).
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
    
    /**
     * Fetches all the properties starting with a given prefix.
     * 
     * @param prefix the prefix
     * @return the properties matching the prefix
     */
    public Properties getProperties(String prefix) {
        Properties ret = new Properties();
        for (String key: properties.stringPropertyNames()) {
            if (key.startsWith(preffix)) {
                ret.put(key, properties.getProperty(key));
            }
        }
        return ret;
    }
    
    /**
     * Converts a key to it's fully qualified name and retrives its value.
     * 
     * @param key the unpreffixed key
     * @return the value
     */
    private String getProperty(String key) {
        return properties.getProperty(preffix + key);
    }
}
