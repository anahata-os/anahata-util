package com.anahata.util.logging.logback;

import ch.qos.logback.classic.spi.ILoggingEvent;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * An error event, invoked through CDI. This contains a list of logback logging events.
 * 
 * @author Robert Nagajek
 */
@AllArgsConstructor
public class ErrorEvent {
    @Getter
    private List<ILoggingEvent> loggingEvents;
}
