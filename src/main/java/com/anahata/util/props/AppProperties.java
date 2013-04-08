package com.anahata.util.props;

import com.anahata.util.env.ApplicationEnvironment;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.Validate;

/**
 * Enhances properties access.
 *
 * @author Robert Nagajek
 */
@Slf4j
public class AppProperties {
    /**
     * The source data.
     */
    @Getter
    private Properties properties;

    /**
     * Constructor using java util properties.
     *
     * @param props
     */
    public AppProperties(Properties props) {
        Validate.notNull(props);
        this.properties = props;
    }

    /**
     * Constructor building properties from
     * <code>application.properties</code> an
     * <code>application-<i>env</i>.properties</code> from classpath.
     *
     * @param env The application environment.
     */
    public AppProperties(ApplicationEnvironment env) {
        Validate.notNull(env);
        properties = new Properties();
        log.debug("Loading properties from file /application.properites");
        PropertiesUtils.load(properties, "/application.properties");
        final String propsFile = "/application-" + env.toString().toLowerCase() + ".properties";
        log.debug("Loading properties from file {}", propsFile);

        try {
            PropertiesUtils.load(properties, propsFile);
        } catch (IllegalArgumentException e) {
            log.warn("No environment specific property file found for: {}", propsFile);
        }

        if (log.isDebugEnabled()) {
            log.debug("Final properties:");
            SortedMap<String, String> propMap = new TreeMap<>();

            for (final String propName : properties.stringPropertyNames()) {
                final String propValue = properties.getProperty(propName);
                propMap.put(propName, propValue);
            }

            for (final String propName : propMap.keySet()) {
                log.debug("{} = {}", propName, propMap.get(propName));
            }
        }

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
        String result = properties.getProperty(key);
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
