package com.anahata.util.logging;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.AppenderBase;
import com.anahata.util.cdi.Cdi;
import java.util.ArrayList;
import java.util.LinkedList;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

/**
 * This is an appender that keeps a cyclic buffer of past logging events, and if an error event is encountered, it
 * notifies a configured caller of the error and sends the past cached logging events. The appender tracks for
 * additional error logs via a timeout so a set of error logs can be notified.
 * 
 * @author Robert Nagajek
 */
@Slf4j
public class ErrorEventAppender extends AppenderBase<ILoggingEvent> {
    /** The buffer size. */
    @Getter
    @Setter
    private int bufferSize = 300;
    
    /** How long to wait for error logs to finish. */
    @Getter
    @Setter
    private long errorTimeout = 300L;
    
    /** The error event listener class name. */
    @Getter
    @Setter
    private String listener;
    
    private LinkedList<ILoggingEvent> logBuffer = new LinkedList<>();
    
    private long lastLogTs;
    
    private State state = State.SEARCHING;
    
    private ErrorEventListener listenerImpl;
    
    @Override
    @SuppressWarnings("unchecked")
    public void start() {
        if (listener == null) {
            addError("The listener has not been set");
            return;
        }
        
        Class clazz;
        
        try {
            clazz = Class.forName(listener);
        } catch (ClassNotFoundException e) {
            addError("The listener class " + listener + " was not found", e);
            return;
        }
        
        if (!ErrorEventListener.class.isAssignableFrom(clazz)) {
            addError("The listener class " + listener + " is not an instance of ErrorEventListener");
            return;
        }
        
        try {
            listenerImpl = (ErrorEventListener)clazz.newInstance();
        } catch (InstantiationException | IllegalAccessException e) {
            addError("The listener class " + listener + " could not be instantiated", e);
            return;
        }
        
        listenerImpl = (ErrorEventListener)Cdi.get(clazz);
        super.start();
    }
    
    @Override
    protected synchronized void append(ILoggingEvent e) {
        lastLogTs = System.currentTimeMillis();
        logBuffer.addLast(e);
        
        if (logBuffer.size() > bufferSize) {
            logBuffer.removeFirst();
        }
        
        if (state == State.SEARCHING && e.getLevel() == Level.ERROR) {
            state = State.FOUND;
            new MonitorThread().start();
        }
        
        if (state == State.FOUND && !e.getLevel().isGreaterOrEqual(Level.ERROR)) {
            state = State.SEARCHING;
        }
    }
    
    private class MonitorThread extends Thread {
        @Override
        public void run() {
            long currTs = System.currentTimeMillis();
            
            while (state == ErrorEventAppender.State.FOUND && (currTs - lastLogTs) < errorTimeout) {
                log.info("Sleeping");
                
                try {
                    sleep(errorTimeout);
                } catch (InterruptedException e) {
                }
                
                currTs = System.currentTimeMillis();
            }
            
            state = ErrorEventAppender.State.SEARCHING;
            listenerImpl.processEvents(new ArrayList<>(logBuffer));
        }
    }
    
    private enum State {
        SEARCHING,
        FOUND;
    }
}
