package com.anahata.util.config.internal;

import java.util.Properties;

/**
 * A factory to provide application properties. This must be implemented through CDI.
 * 
 * @author Robert Nagajek
 */
public interface ApplicationPropertiesFactory {
    /**
     * Prefix for anahata-util properties.
     */
    public static final String ANAHATA_UTIL_PROPS_PREFIX = "anahatautil";
    
    /**
     * Get the application properties.
     * 
     * @return The application properties.
     */
    public Properties getAppProperties();
}
