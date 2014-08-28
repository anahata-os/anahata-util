/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.reflect;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * An invocation handler that does nothing and always returns null.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class DoNothingInvocationHandler implements InvocationHandler {

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        return null;
    }

    public static <T> T newProxy(Class<T> c) {
        return (T)Proxy.newProxyInstance(DoNothingInvocationHandler.class.getClassLoader(), new Class[]{c},
                new DoNothingInvocationHandler());
    }

}
