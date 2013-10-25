/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.transport;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import lombok.extern.slf4j.Slf4j;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Slf4j
public class ServiceLookupUtils {
    public static <T> T serviceLookup(Class<T> serviceInterface) throws ClassNotFoundException, NamingException,
            SecurityException {

        Class<?> serviceImpl = loadClass(serviceInterface.getName() + "Impl");

        String lookupName2 = "java:module/" + serviceImpl.getSimpleName();
        String lookupName1 = lookupName2 + "!" + serviceInterface.getName();

        log.trace("Looking ejb by jndi name {}", lookupName1);
        InitialContext ctx = new InitialContext();
        long ts = System.currentTimeMillis();
        T ret;
        try {
            log.trace("Looking ejb by jndi name {}", lookupName1);
            ret = (T)ctx.lookup(lookupName1);
        } catch (Exception e) {

            log.trace("Looking ejb by jndi name {}", lookupName2);
            ret = (T)ctx.lookup(lookupName2);
        }
        ts = System.currentTimeMillis() - ts;
        log.trace("Looking ejb by jndi {} took {} ", ts);
        return ret;

    }

    private static Class<?> loadClass(String className) throws ClassNotFoundException {
        ClassLoader loader = Thread.currentThread().getContextClassLoader();

        if (loader != null) {
            return Class.forName(className, false, loader);
        }

        return Class.forName(className);
    }
}
