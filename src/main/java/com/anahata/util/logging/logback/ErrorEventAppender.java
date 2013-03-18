package com.anahata.util.logging.logback;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.AppenderBase;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import javax.enterprise.event.Event;
import javax.inject.Inject;
import javax.inject.Singleton;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

/**
 * This is an appender that keeps a cyclic buffer of past logging events, and if an error event is encountered, it
 * notifies a CDI observer of the error and sends the past cached logging events. The appender tracks for additional
 * error logs via a timeout so a set of error logs can be notified.
 * 
 * @author Robert Nagajek
 */
@Singleton
public class ErrorEventAppender extends AppenderBase<ILoggingEvent> {
    /** The buffer size. */
    @Getter
    @Setter
    private int bufferSize = 300;
    
    /** How long to wait for error logs to finish. */
    @Getter
    @Setter
    private long errorTimeout = 300L;
    
    /** Log buffer protected for concurrent access. */
    @Getter(AccessLevel.PACKAGE)
    private Deque<ILoggingEvent> logBuffer = new ConcurrentLinkedDeque<>();
    
    /** The last timestamp of a logging action. */
    @Getter(AccessLevel.PACKAGE)
    private long lastLogTs;
    
    /** The current state of log parsing. */
    @Getter(AccessLevel.PACKAGE)
    @Setter(AccessLevel.PACKAGE)
    private State state = State.SEARCHING;
    
    /** The event to send to observers listening for error events. */
    @Inject
    private Event<ErrorEventAppender> eventMonitor;
    
    /**
     * Append a logging event. Note that the parent method calling this is synchronized, so it's thread safe.
     * 
     * @param e The logging event.
     */
    @Override
    protected void append(ILoggingEvent e) {
        lastLogTs = e.getTimeStamp();
        boolean errorOrHigher = e.getLevel().isGreaterOrEqual(Level.ERROR);
        
        logBuffer.addLast(e);
        
        if (logBuffer.size() > bufferSize) {
            logBuffer.removeFirst();
        }
        
        if (state == State.SEARCHING && errorOrHigher) {
            state = State.FOUND;
            
            // Notify listeners of the logging event.
            eventMonitor.fire(this);
        }
        
        if (state == State.FOUND && !errorOrHigher) {
            state = State.SEARCHING;
        }
    }
    
    /**
     * Get the current set of buffered logging events.
     * 
     * @return The logging events. Never null.
     */
    public synchronized List<ILoggingEvent> getLoggingEvents() {
        return new ArrayList<>(logBuffer);
    }
    
    enum State {
        SEARCHING,
        FOUND;
    }
}
