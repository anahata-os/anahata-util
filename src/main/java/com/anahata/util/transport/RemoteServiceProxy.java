/*
 *  Copyright Â© - 2013 Anahata Technologies.
 */
package com.anahata.util.transport;

import java.lang.reflect.InvocationHandler;
import lombok.Setter;

/**
 *
 * @author Vijay
 */
public abstract class RemoteServiceProxy implements InvocationHandler {

    @Setter
    protected Object service;

}
