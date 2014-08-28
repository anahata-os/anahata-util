package com.anahata.util.logging.slf4j;

import javax.validation.ConstraintViolationException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.slf4j.Logger;

/**
 * Log constraint violations.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ConstraintLogger {
    /**
     * Log an exception, and any constraint violations that may exist. Logging is done at ERROR level.
     * 
     * @param log The SLF4J logger to log to.
     * @param t The throwable.
     */
    public static void logConstraints(Logger log, Throwable t) {
        log.error("Exception thrown", t);
        Throwable next = t;
        logConstraintViolationException(log, t);

        while (next.getCause() != null) {
            next = next.getCause();
            logConstraintViolationException(log, next);
        }
    }
    
    private static void logConstraintViolationException(Logger log, Throwable t) {
        if (t instanceof ConstraintViolationException) {
            ConstraintViolationException cve = (ConstraintViolationException)t;

            for (Object o : cve.getConstraintViolations()) {
                log.error("Constraint violation: {}", o);
            }
        }
    }
}
