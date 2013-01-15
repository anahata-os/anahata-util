package com.anahata.util.sysparam;

import java.util.Properties;

/**
 * This must be implemented through CDI to provide application properties.
 * 
 * @author Robert Nagajek
 */
public interface ApplicationProperties {
    /**
     * Get the application properties.
     * 
     * @return The application properties.
     */
    public Properties getAppProperties();
}
