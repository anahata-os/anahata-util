/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.transport.rpc;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public final class RpcException extends Exception {
    /**
     * Creates a new instance of
     * <code>RpcException</code> without detail message.
     */
    public RpcException() {
    }

    /**
     * Constructs an instance of
     * <code>RpcException</code> with the specified detail message.
     *
     * @param msg the detail message.
     */
    public RpcException(String msg) {
        super(msg);
    }

    public RpcException(String message, Throwable cause) {
        super(message, cause);
    }
}
