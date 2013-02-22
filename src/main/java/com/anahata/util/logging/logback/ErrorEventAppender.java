package com.anahata.util.logging.logback;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.classic.spi.LoggingEvent;
import ch.qos.logback.classic.spi.ThrowableProxy;
import ch.qos.logback.core.AppenderBase;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import javax.enterprise.event.Event;
import javax.inject.Inject;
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
public class ErrorEventAppender extends AppenderBase<ILoggingEvent> {
    /**
     * A singleton instance so clients can get the current log buffer. It would be better to make this
     * @ApplicationScoped but it doesn't work when injecting this class.
     */
    private static ErrorEventAppender instance;
    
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
    
    public ErrorEventAppender() {
        instance = this;
    }
    
    /**
     * Append a logging event. Note that the parent method calling this is synchronized, so it's thread safe.
     * 
     * @param e The logging event.
     */
    @Override
    protected void append(ILoggingEvent e) {
        lastLogTs = e.getTimeStamp();
        boolean errorOrHigher = e.getLevel().isGreaterOrEqual(Level.ERROR);
        
        // Special processing for JavaFX warnings which will get logged as errors.
        
        if (e.getLoggerName().equals("com.sun.javafx.logging.PlatformLogger") && errorOrHigher
                && e.getFormattedMessage().startsWith("WARNING:")) {
            LoggingEvent le = new LoggingEvent();
            le.setArgumentArray(e.getArgumentArray());
            le.setCallerData(e.getCallerData());
            le.setLevel(Level.WARN);
            le.setLoggerContextRemoteView(e.getLoggerContextVO());
            le.setLoggerName(e.getLoggerName());
            le.setMDCPropertyMap(e.getMDCPropertyMap());
            le.setMarker(e.getMarker());
            le.setMessage(e.getMessage());
            le.setThreadName(e.getThreadName());
            le.setThrowableProxy((ThrowableProxy)e.getThrowableProxy());
            le.setTimeStamp(e.getTimeStamp());
            errorOrHigher = false;
            e = le;
        }
        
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
    public static synchronized List<ILoggingEvent> getLoggingEvents() {
        return new ArrayList<>(instance.logBuffer);
    }
    
    enum State {
        SEARCHING,
        FOUND;
    }
}
