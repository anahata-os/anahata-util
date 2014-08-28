package com.anahata.util.logging.logback;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.filter.AbstractMatcherFilter;
import ch.qos.logback.core.spi.FilterReply;
import lombok.Getter;
import lombok.Setter;
import org.slf4j.MDC;

/**
 * Filter by MDC.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Getter
@Setter
public final class MdcFilter extends AbstractMatcherFilter<ILoggingEvent> {
    private String key;

    private String value;

    @Override
    public FilterReply decide(ILoggingEvent event) {
        if (key == null || value == null) {
            return onMatch;
        }
        
        String val = MDC.get(key);
        
        if (value.equals(val)) {
            return onMatch;
        }
        
        return onMismatch;
    }
}
