package com.anahata.util.logging;

import ch.qos.logback.classic.spi.ILoggingEvent;
import java.util.List;

/**
 * Listen to error logging events.
 * 
 * @author Robert Nagajek
 */
public interface ErrorEventListener {
    /**
     * When ERROR logs are encountered, this method will process the events which will contain an arbitrary past
     * number of events.
     * 
     * @param events The events. Never null.
     */
    public void processEvents(List<ILoggingEvent> events);
}
