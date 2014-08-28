package com.anahata.util.logging.logback;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.filter.AbstractMatcherFilter;
import ch.qos.logback.core.spi.FilterReply;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;

/**
 * A Logback filter for markers. An example of usage:
 *
 * <pre>
 *   &lt;filter class="com.anahata.util.logging.logback.MarkerFilter"&gt;
 *     &lt;marker&gt;BackgroundProcess&lt;/marker&gt;
 *     &lt;onMatch&gt;DENY&lt;/onMatch&gt;
 *     &lt;onMismatch&gt;NEUTRAL&lt;/onMismatch&gt;
 *   &lt;/filter&gt;
 * </pre>
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public final class MarkerFilter extends AbstractMatcherFilter<ILoggingEvent> {
    private Marker markerToMatch = null;

    @Override
    public void start() {
        if (markerToMatch != null) {
            super.start();
        } else {
            addError("No marker set yet");
        }
    }

    @Override
    public FilterReply decide(ILoggingEvent event) {
        Marker marker = event.getMarker();

        if (!isStarted()) {
            return FilterReply.NEUTRAL;
        }

        if (marker == null) {
            return onMismatch;
        }

        if (markerToMatch.contains(marker)) {
            return onMatch;
        }

        return onMismatch;
    }

    public void setMarker(String markerStr) {
        if (markerStr != null) {
            markerToMatch = MarkerFactory.getMarker(markerStr);
        } else {
            markerToMatch = null;
        }
    }
}
