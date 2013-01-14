package com.anahata.util.cdi;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.jboss.weld.environment.se.Weld;
import org.jboss.weld.environment.se.WeldContainer;

/**
 * Global CDI context.
 * 
 * @author Robert Nagajek
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Cdi {
    @Getter
    private static WeldContainer weld = new Weld().initialize();
    
    /**
     * Get a CDI instance of a class.
     * 
     * @param <T> The type.
     * @param clazz The class.
     * @return The instance.
     */
    public static <T> T get(Class<T> clazz) {
        return weld.instance().select(clazz).get();
    }
}
