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

        String lookupName = "java:module/" + serviceImpl.getSimpleName();

        log.info("Looking ejb by jndi name {}", lookupName);
        InitialContext ctx = new InitialContext();
        long ts = System.currentTimeMillis();
        T ret;
        try {
            log.info("Looking ejb by jndi name {}", lookupName);
            ret = (T)ctx.lookup(lookupName);
        } catch (Exception e) {
            lookupName += "!" + serviceInterface.getName();
            log.info("Looking ejb by jndi name {}", lookupName);
            ret = (T)ctx.lookup(lookupName);
        }
        ts = System.currentTimeMillis() - ts;
        log.debug("Looking ejb by jndi name {} took {} ", lookupName, ts);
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
