package com.anahata.util.error;

/**
 * An exception processing an error.
 * 
 * @author Robert Nagajek
 */
public class ErrorLodgementException extends Exception {
    public ErrorLodgementException() {
    }

    public ErrorLodgementException(String message) {
        super(message);
    }

    public ErrorLodgementException(String message, Throwable cause) {
        super(message, cause);
    }

    public ErrorLodgementException(Throwable cause) {
        super(cause);
    }
}
