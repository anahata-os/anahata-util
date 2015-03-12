/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.concurrent;

import java.lang.Thread.UncaughtExceptionHandler;
import lombok.AllArgsConstructor;
import org.apache.commons.logging.LogFactory;
/**
 * An uncaught exception handler that just logs the error.
 * 
 * @author pablo
 */
@AllArgsConstructor
public class BasicUncaughtExceptionHandler implements UncaughtExceptionHandler{
    private Class loggerClass;

    @Override
    public void uncaughtException(Thread t, Throwable e) {
        LogFactory.getLog(loggerClass).error("Uncaught Exception on thread " + t.getName(), e);
    }
    
}
