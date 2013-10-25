package com.anahata.util.transport;

import com.anahata.util.application.JWSUtils;
import com.anahata.util.config.internal.AnahataUtilConfig;
import com.anahata.util.logging.RemoteServiceLogger;
import com.anahata.util.transport.rpc.RpcInvocationHandler;
import com.anahata.util.transport.rpc.RpcStreamer;
import com.caucho.hessian.client.HessianProxyFactory;
import java.lang.reflect.Proxy;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Instance;
import javax.inject.Inject;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.Validate;

/**
 * CDI producer for hessian service implementations.
 *
 * @author Robert Nagajek
 */
@Slf4j
@ApplicationScoped
public class RemoteServiceFactory {
    /**
     * Path to hessian servlet.
     */
    private static final String HESSIAN_SERVLET_PATH = "/hessian/";

    private static final String RPC_SERVLET_PATH = "/rpc/";

    @Inject
    private AnahataUtilConfig config;

    @Inject
    private JWSUtils jwsUtils;

    @Inject
    private Instance<RemoteServiceLogger> removeServiceLoggerFactory;

    /**
     * Keeps the base hessian URL which will be used in all hessian calls.
     */
    private String baseHessianURL;

    /**
     * Keeps the base hessian URL which will be used in all hessian calls.
     */
    private URL rpcURL;

    /**
     * The hessian factory.
     */
    private HessianProxyFactory factory = new HessianProxyFactory();

    /**
     * The remote EJB initial context.
     */
    private InitialContext remoteEJBInitialContext = null;

    /**
     * Cache so services only have to be looked up once.
     */
    private HashMap<Class, Object> cache = new HashMap();

    /**
     * Default Constructor, calculates the base hessian url.
     */
    @PostConstruct
    public void postConstruct() {
        //this is needed to allow 2 service methods to have same method name but different method signature
        factory.setOverloadEnabled(true);

        String user = config.getAutoLoginUser();
        String password = config.getAutoLoginPassword();

        if (user != null && password != null) {
            log.info("Using auto-login with user {}", user);
            factory.setUser(user);
            factory.setPassword(password);
        }

        this.baseHessianURL = jwsUtils.getApplicationURL() + HESSIAN_SERVLET_PATH;
        log.info("base hessian URL = " + baseHessianURL);
        try {
            rpcURL = new URL(jwsUtils.getApplicationURL() + RPC_SERVLET_PATH);
            log.info("base rpc URL = " + baseHessianURL);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Creates a hessian client stub instance for a given interface
     *
     * @param <T>   Class type to instantiate.
     * @param clazz The class to instantiate.
     * @return The instantiated object.
     * @throws IllegalArgumentException If clazz is not an interface.
     * @throws MalformedURLException    If an error creating the url for the hessian client occurs.
     */
    @SuppressWarnings("unchecked")
    public <T> T create(Class<T> clazz) throws IllegalArgumentException, MalformedURLException, NamingException {
        Validate.isTrue(clazz.isInterface());

        T service = (T)cache.get(clazz);
        if (service != null) {
            return service;
        }
        if (config.getTransportLayer() == TransportLayer.HESSIAN) {
            service = createHessianProxy(clazz);
        } else if (config.getTransportLayer() == TransportLayer.RPC) {
            service = createRpcProxy(clazz);
        } else if (config.getTransportLayer() == TransportLayer.EJB) {
            service = createRemoteEJBProxy(clazz);
        } else {
            throw new IllegalStateException("Transport Layer: " + config.getTransportLayer() + " Not implemeneted");
        }

        if (config.isTransportLogging()) {
            RemoteServiceLogger logger = removeServiceLoggerFactory.get();
            logger.setRemoteProxy(service);
            log.debug("Wrapping remote service client {} created in logger {} : ", service, logger);
            service = (T)Proxy.newProxyInstance(service.getClass().getClassLoader(), new Class<?>[]{clazz}, logger);
        }

        cache.put(clazz, service);

        //Add logger
        return service;

    }

    public <T> T createHessianProxy(Class<T> type) throws MalformedURLException {
        String url = baseHessianURL + type.getName();
        log.debug("Creating service hessian client for class {}. URL: {}", type.getName(), url);
        T service = (T)factory.create(type, url);
        log.debug("Service hessian client created: " + service);
        return service;
    }

    public <T> T createRpcProxy(Class<T> type) throws MalformedURLException {
        RpcInvocationHandler handler = new RpcInvocationHandler(rpcURL, type);
        T service = (T)Proxy.newProxyInstance(getClass().getClassLoader(), new Class<?>[]{type}, handler);
        log.debug("Service rpc client created: " + service);
        return service;
    }

    public <T> T createRemoteEJBProxy(Class<T> type) throws MalformedURLException, NamingException {

        String ejbModuleName = config.getEjbTransportModuleName();
        if (ejbModuleName == null) {
            log.debug("ejb module name not specified, will attempt application context path as module name");
            ejbModuleName = jwsUtils.getApplicationContextPath();
        }
        String s = "java:global/" + ejbModuleName + "/" + type.getSimpleName() + "Impl!" + type.getName();
        log.debug("Looking up {}", s);
        long ts = System.currentTimeMillis();
        T ret = (T)getRemoteEJBInitialContext().lookup(s);
        ts = System.currentTimeMillis() - ts;
        log.debug("Looking up {} took {}", s, ts);
        return ret;
    }

    private synchronized InitialContext getRemoteEJBInitialContext() throws MalformedURLException, NamingException {
        if (remoteEJBInitialContext == null) {
            URL url = new URL(jwsUtils.getApplicationURL());
            Hashtable props = new Hashtable();
            props.put("org.omg.CORBA.ORBInitialHost", url.getHost());
            props.put("org.omg.CORBA.ORBInitialPort", "3700");
            remoteEJBInitialContext = new InitialContext(props);
        }
        return remoteEJBInitialContext;
    }
}
