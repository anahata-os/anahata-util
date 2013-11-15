package com.anahata.util.jpa;

import java.net.URL;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;

/**
 * Classpath utilities.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ClasspathUtils {
    /**
     * Get a resource from the classpath.
     * 
     * @param name The resource name. Required.
     * @return The URL for the resource, or null if not found.
     */
    public static URL getResource(String name) {
        Validate.notNull(name);
        URL url = Thread.currentThread().getContextClassLoader().getResource(name);
        
        if (url == null) {
            url = ClasspathUtils.class.getResource(name);
        }
        
        return url;
    }
    
    /**
     * Get a resource from the classpath using the given classloader as first preference.
     * 
     * @param name The resource name. Required.
     * @param classLoader The classloader to load objects from.
     * @return The URL for the resource, or null if not found.
     */
    public static URL getResource(String name, ClassLoader classLoader) {
        Validate.notNull(name);
        Validate.notNull(classLoader);
        URL url = classLoader.getResource(name);
        
        if (url == null) {
            url = Thread.currentThread().getContextClassLoader().getResource(name);
        }
        
        if (url == null) {
            url = ClasspathUtils.class.getResource(name);
        }
        
        return url;
    }
}
