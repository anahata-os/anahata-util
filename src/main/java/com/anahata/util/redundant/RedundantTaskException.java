/*
 *  Copyright © - 2014 Anahata Technologies.
 */
package com.anahata.util.redundant;

import java.util.Collection;
import lombok.Getter;
import org.apache.commons.lang3.exception.ExceptionUtils;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class RedundantTaskException extends RuntimeException {
    @Getter
    private Collection<Throwable> exceptions;

    public RedundantTaskException(String message, Collection<Throwable> errors) {
        super(message + exceptionsToString(errors));
        this.exceptions = errors;
    }

    private static String exceptionsToString(Collection<Throwable> errors) {
        StringBuilder sb = new StringBuilder();
        int counter = 1;
        for (Throwable object : errors) {
            sb.append("\nException ").append(counter++).append(" of ").append(errors.size()).append("\n");
            sb.append(ExceptionUtils.getStackTrace(object));
        }
        return sb.toString();
    }

}
