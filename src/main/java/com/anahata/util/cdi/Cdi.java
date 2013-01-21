package com.anahata.util.cdi;

import javax.enterprise.context.spi.CreationalContext;
import javax.enterprise.inject.spi.Bean;
import javax.enterprise.inject.spi.BeanManager;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;
import org.jboss.weld.environment.se.Weld;
import org.jboss.weld.environment.se.WeldContainer;

/**
 * Obtain CDI managed instances of classes. This works in Java SE (using Weld SE) and Java EE.
 * 
 * @author Robert Nagajek
 */
public final class Cdi {
    private static final Cdi INSTANCE = new Cdi();
    
    private boolean se;
    
    private WeldContainer weld = null;
    
    private Cdi() {
        try {
            Class.forName("org.jboss.weld.environment.se.Weld");
            se = true;
            weld = new Weld().initialize();
        } catch (ClassNotFoundException e) {
            se = false;
        }
    }
    
    /**
     * Determine if the CDI environment is Java SE or not.
     * 
     * @return true if Java SE, false if Java EE.
     */
    public static boolean isSe() {
        return INSTANCE.se;
    }
    
    /**
     * Get a CDI instance of a class.
     * 
     * @param <T> The type.
     * @param clazz The class.
     * @return The instance.
     */
    public static <T> T get(Class<T> clazz) {
        return INSTANCE.getBean(clazz);
    }
    
    private <T> T getBean(Class<T> clazz) {
        Validate.notNull(clazz);
        
        if (se) {
            return weld.instance().select(clazz).get();
        }
        
        final String name = StringUtils.uncapitalize(clazz.getSimpleName());
        BeanManager bm = getBeanManager();
        Bean<?> bean = bm.getBeans(name).iterator().next();
        CreationalContext<?> ctx = bm.createCreationalContext(bean);
        @SuppressWarnings("unchecked")
        T result = (T)bm.getReference(bean, clazz, ctx);
        return result;
    }
    
    /**
     * Get the CDI bean manager.
     * 
     * @return The bean manager.
     * @throws RuntimeException If the bean manager can't be found.
     */
    private static BeanManager getBeanManager() {
        try {
            InitialContext ic = new InitialContext();
            return (BeanManager)ic.lookup("java:comp/BeanManager");
        } catch (NamingException e) {
            throw new RuntimeException(e);
        }
    }
}
