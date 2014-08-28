package com.anahata.util.jsf;

import org.apache.commons.lang3.StringUtils;

/**
 * Utility methods for JSF.
 * @author Pablo Rodriguez Pina (pablo at anahata-it.com)
 */
public final class JSFUtils {
    /**
     * Helper class, no constructor.
     */
    private JSFUtils() {
    }

    public static String beanReference(Class c) {
        return el(defaultBeanName(c));
    }

    /**
     * Retrieves the JSF default bean name for a given class by simply converting the class name 
     * first character to lower case.
     * 
     * @param c the class
     * @return the JSF default bean name.
     */
    public static String defaultBeanName(Class c) {
        return StringUtils.uncapitalize(c.getSimpleName());
    }

    /**
     * Converts a JSF variable to the EL format by wrapping it with: <code>#{ + var +}</code>.
     * 
     * @param var the name of the variable 
     * @return <code>#{var}</code>
     */
    public static String el(String var) {
        return "#{" + var + "}";
    }
    

}
