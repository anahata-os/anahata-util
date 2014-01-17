package com.anahata.util.transport;

import java.net.MalformedURLException;
import javax.naming.NamingException;

/**
 * CDI producer for hessian service implementations.
 *
 * @author Robert Nagajek
 */
public interface RemoteServiceFactory {
    /**
     * Creates a hessian client stub instance for a given interface
     *
     * @param <T>   Class type to instantiate.
     * @param clazz The class to instantiate.
     * @return The instantiated object.
     * @throws IllegalArgumentException If clazz is not an interface.
     * @throws MalformedURLException    If an error creating the url for the hessian client occurs.
     * @throws NamingException          If there is a jndi lookup error.
     */
    @SuppressWarnings("unchecked")
    <T> T create(Class<T> clazz) throws IllegalArgumentException, MalformedURLException, NamingException;

    <T> T createHessianProxy(Class<T> type) throws MalformedURLException;

    <T> T createRpcProxy(Class<T> type) throws MalformedURLException;

    <T> T createRemoteEJBProxy(Class<T> type) throws MalformedURLException, NamingException;
}
