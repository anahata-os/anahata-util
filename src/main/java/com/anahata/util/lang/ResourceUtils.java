package com.anahata.util.lang;

import java.net.URL;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;

/**
 * Resource utilities.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ResourceUtils {
    /**
     * Get a resource from the classpath.
     * 
     * @param name The resource name. This is the absolute path, not starting with a slash, e.g. com/foo/bar/Fred.png.
     *             Required.
     * @return The URL for the resource, or null if not found.
     * @throws NullPointerException If any arg is null.
     */
    public static URL getResource(String name) {
        Validate.notNull(name);
        URL url = Thread.currentThread().getContextClassLoader().getResource(name);
        
        if (url == null) {
            url = ResourceUtils.class.getResource(name);
        }
        
        if (url == null) {
            url = ResourceUtils.class.getClassLoader().getResource(name);
        }
        
        if (url == null) {
            url = ClassLoader.getSystemResource(name);
        }
        
        return url;
    }
    
    /**
     * Get a resource from the classpath using the given classloader as first preference.
     * 
     * @param name        The resource name. This is the absolute path, not starting with a slash, e.g.
     *                    com/foo/bar/Fred.png. Required.
     * @param classLoader The classloader to load objects from. Required.
     * @return The URL for the resource, or null if not found.
     * @throws NullPointerException If any arg is null.
     */
    public static URL getResource(String name, ClassLoader classLoader) {
        Validate.notNull(name);
        Validate.notNull(classLoader);
        URL url = classLoader.getResource(name);
        
        if (url == null) {
            url = Thread.currentThread().getContextClassLoader().getResource(name);
        }
        
        if (url == null) {
            url = ResourceUtils.class.getClassLoader().getResource(name);
        }
        
        if (url == null) {
            url = ClassLoader.getSystemResource(name);
        }
        
        return url;
    }
}
