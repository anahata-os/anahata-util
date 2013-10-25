/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.transport.rpc;

import java.io.Serializable;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.SerializationUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;

/**
 * A server side error on a RPC call.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@NoArgsConstructor
public class RcpError implements Serializable {
    /**
     * The serialized exception.
     */
    private byte[] exception;

    /**
     * The exception stack trace in string format.
     */
    private String exceptionString;

    /**
     * Constructor giving the server side exception.
     *
     * @param t
     */
    public RcpError(Throwable t) {
        exception = SerializationUtils.serialize(t);
        exceptionString = ExceptionUtils.getStackTrace(t);
    }

    /**
     * Gets the server side exception if it can be deserialized or a {@link NonDeserializableException} with a string
     * version of the server side exception stack trace if it can't.
     *
     * @return
     */
    public Throwable getException() {
        try {
            return (Throwable)SerializationUtils.deserialize(exception);
        } catch (Exception e) {
            return new NonDeserializableException(exceptionString);
        }
    }

    /**
     * the server side exception if it can be deserialized or a {@link NonDeserializableException} with a string version
     * of the server side exception stack trace if it can't.
     *
     * @throws Throwable
     */
    public void doThrow() throws Throwable {
        throw getException();
    }

    @Override
    public String toString() {
        return "RcpError{" + "exception=" + exception + ", exceptionString=" + exceptionString + '}';
    }
}
