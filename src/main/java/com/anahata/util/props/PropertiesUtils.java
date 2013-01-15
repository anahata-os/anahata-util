package com.anahata.util.props;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.Validate;

/**
 * Properites utilities.
 * 
 * @author Robert Nagajek
 */
@Slf4j
public final class PropertiesUtils {
    private PropertiesUtils() {
    }
    
    /**
     * Load properites from a properties file on the classpath. If the file isn't found, this will do nothing.
     * 
     * @param props The properties file, mandatory.
     * @param propFileName The name of the properties file, using an absolute
     *         reference such as "/a/b/c.properties", mandatory.
     * @throws NullPointerException If any arguments are null.
     * @throws RuntimeException If the propeties file can't be loaded due to an IO exception.
     */
    public static void load(Properties props, String propFileName) {
        Validate.notNull(props);
        Validate.notNull(propFileName);
        
        try (
            InputStream is = PropertiesUtils.class.getResourceAsStream(propFileName);
        ) {
            if (is != null) {
                props.load(is);
            }
        } catch (IOException e) {
            log.error("Error loading properties file " + propFileName, e);
            throw new RuntimeException(e);
        }
    }
}
