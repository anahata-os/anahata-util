package com.anahata.util.logging;

import java.util.logging.Level;
import java.util.logging.Logger;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Convenience methods for JUL (Java Util Logging).
 * 
 * @author pablo
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class JULUtils {

    /**
     * When retrieving the calling class or method, the number of method calls between the caller of this class
     * and {@link #getCallingStackTraceElement()}.
     */
    private static final int STACK_ELEMENTS_TO_CALLER = 3;
    
    /**
     * @return a {@link java.util.logging.Logger} whose name is the calling classes name.
     */
    public static Logger getLogger() {
        return Logger.getLogger(getCallingClassName());
    }
    
    /**
     * Logs an exception with SEVERE level.
     * 
     * @param msg the message
     * @param t the exception
     */
    public static void exception(String msg, Throwable t) {
        Logger.getLogger(getCallingClassName()).log(Level.SEVERE, msg, t);
    }


    /**
     * Convenience method for {@link java.util.logging.Logger#exiting(java.lang.String, java.lang.String)}
     * that saves passing class name and method name by calculating it from the given stack.
     * 
     */
    public static void exiting() {
        Logger.getLogger(getCallingClassName()).exiting(getCallingClassName(), getCallingMethod());
    }

    /**
     * Convenience method for 
     * {@link java.util.logging.Logger#exiting(java.lang.String, java.lang.String, java.lang.Object)}
     * that saves passing class name and method name by calculating it from the given stack.
     * 
     * @param result - as in 
     * {@link java.util.logging.Logger#exiting(java.lang.String, java.lang.String, java.lang.Object)}
     */
    public static void exiting(Object result) {
        Logger.getLogger(getCallingClassName()).exiting(getCallingClassName(), getCallingMethod(), result);
    }

    /**
     * Convenience method for {@link java.util.logging.Logger#entering(java.lang.String, java.lang.String) 
     * that saves passing class name and method name by calculating it from the given stack.
     * 
     */
    public static void entering() {

        Logger.getLogger(getCallingClassName()).entering(getCallingClassName(), getCallingMethod());
    }

    /**
     * Convenience method for
     * {@link java.util.logging.Logger#entering(java.lang.String, java.lang.String, java.lang.Object[])
     * that saves passing class name and method name by calculating it from the given stack.
     * 
     * @param params - as in
     * {@link java.util.logging.Logger#entering(java.lang.String, java.lang.String, java.lang.Object[])
     */
    public static void entering(Object... params) {
        Logger.getLogger(getCallingClassName()).entering(getCallingClassName(), getCallingMethod(), params);
    }

    //-----------------------------
    //Private methods
    //-----------------------------

    /**
     * @return the calling class name (from the current stack).
     */
    private static String getCallingClassName() {
        return getCallingStackTraceElement().getClassName();
    }

    /**
     * @return the calling method name (from the current stack).
     */
    private static String getCallingMethod() {
        return getCallingStackTraceElement().getMethodName();
    }

    /**
     * @return the calling stack trace element, knowing that the first three lines are within this class.
     */
    private static StackTraceElement getCallingStackTraceElement() {
        Exception e = new Exception();
        StackTraceElement[] ste = e.getStackTrace();
        StackTraceElement caller = ste[STACK_ELEMENTS_TO_CALLER];
        return caller;
    }


}
