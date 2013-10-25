/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.transport.rpc;

import lombok.AllArgsConstructor;

/**
 * Represents a server side exception that can not be deserialized with the client-side classpath.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class NonDeserializableException extends RuntimeException {
    public NonDeserializableException(String stackTraceString) {
        super(stackTraceString);
    }
}
