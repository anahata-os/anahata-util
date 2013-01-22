package com.anahata.util.error;

/**
 * Manage recording application errors. This must be injected with CDI, and an implementation configured in beans.xml.
 * 
 * @author Robert Nagajek
 */
public interface ErrorService {
    /**
     * Lodge an error. Depending on the implementation, this may attempt to perform an optimal lodgement so duplicates
     * are not lodged.
     * 
     * @param error The error. Required.
     * @throws ErrorLodgementException If there is an exception attempting to lodge the error.
     * @throws NullPointerException If error is null.
     */
    public void lodge(ErrorDetail error) throws ErrorLodgementException;
}
