/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.logging.logback;

import com.anahata.util.cdi.Cdi;
import com.anahata.util.logging.logback.ErrorEventAppender.State;
import java.util.ArrayList;
import javax.ejb.Asynchronous;
import javax.ejb.Singleton;
import javax.enterprise.event.Event;
import javax.enterprise.event.Observes;
import javax.enterprise.inject.Any;
import javax.inject.Inject;

/**
 * Monitor error logging events. In a Java EE environment, this will run as a singleton and asynchronous execution so
 * that the logback appender producing events does not block. In a Java SE environment, it spawns its own thread.
 * 
 * @author Robert Nagajek
 */
@Singleton
public class ErrorEventAppenderMonitor {
    @Inject
    @Any
    private Event<ErrorEvent> errorEvent;
    
    private ErrorEventAppender appender;
    
    /**
     * Event observer for the error event appender. Initiates a monitoring process that checks for additional error
     * logs up to a defined timeout value configured in the appender.
     * 
     * @param appender The appender.
     */
    @Asynchronous
    public void processError(@Observes ErrorEventAppender appender) {
        this.appender = appender;
        
        if (Cdi.isSe()) {
            new JavaSeMonitor().start();
        } else {
            process();
        }
    }
    
    private void process() {
        long currTs = System.currentTimeMillis();
        boolean found = appender.getState() == State.FOUND;

        while (appender.getState() == State.FOUND && (currTs - appender.getLastLogTs()) < appender.getErrorTimeout()) {
            found = true;
            
            try {
                Thread.sleep(appender.getErrorTimeout());
            } catch (InterruptedException e1) {
            }
            
            currTs = System.currentTimeMillis();
        }

        appender.setState(State.SEARCHING);
        
        if (found) {
            errorEvent.fire(new ErrorEvent(new ArrayList<>(appender.getLogBuffer())));
        }
    }
    
    private class JavaSeMonitor extends Thread {
        @Override
        public void run() {
            process();
        }
    }
}
