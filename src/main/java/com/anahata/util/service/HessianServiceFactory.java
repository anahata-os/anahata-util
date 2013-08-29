package com.anahata.util.service;

import com.anahata.util.application.JWSUtils;
import com.anahata.util.config.internal.AnahataUtilConfig;
import com.anahata.util.logging.RemoteServiceLogger;
import com.caucho.hessian.client.HessianProxyFactory;
import java.lang.reflect.Proxy;
import java.net.MalformedURLException;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Instance;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.Validate;

/**
 * CDI producer for hessian service implementations.
 *
 * @author Robert Nagajek
 */
@Slf4j
@ApplicationScoped
public class HessianServiceFactory {
    /**
     * Path to hessian servlet.
     */
    private static final String HESSIAN_SERVLET_PATH = "/hessian/";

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

    private HessianProxyFactory factory = new HessianProxyFactory();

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
    public <T> T create(Class<T> clazz) throws IllegalArgumentException, MalformedURLException {
        Validate.isTrue(clazz.isInterface());
        String url = baseHessianURL + clazz.getName();
        log.debug("Creating service hessian client for class {}. URL: {}", clazz.getName(), url);
        T service = (T)factory.create(clazz, url);
        log.debug("Service hessian client created: " + service);
        RemoteServiceLogger logger = removeServiceLoggerFactory.get();
        logger.setHessianProxy(service);
        log.debug("Wrapping hessian client {} created in logger {} : ", service, logger);
        return (T)Proxy.newProxyInstance(service.getClass().getClassLoader(), new Class<?>[]{clazz}, logger);
    }
}
