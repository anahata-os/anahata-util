package com.anahata.util.sysparam;

import java.util.Properties;

/**
 * A data source for system properties.
 *
 * @author Robert Nagajek
 */
public interface SystemParameterDataSource {
    /**
     * Load fresh system parameters. The implementer of this class should not cache any values, they must always be
     * reloaded.
     * 
     * @return The properties.
     */
    public Properties load();
}
