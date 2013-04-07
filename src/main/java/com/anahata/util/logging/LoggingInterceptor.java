/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.logging;

import com.anahata.util.web.remoteinfo.RemoteInfo;
import java.io.Serializable;
import javax.inject.Inject;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Logged
@Interceptor
@Slf4j
public class LoggingInterceptor implements Serializable {
    @Inject
    private RemoteInfo remoteInfo;

    public LoggingInterceptor() {
    }

    @AroundInvoke
    public Object log(InvocationContext invocationContext) throws Exception {

        try {
            log.trace("Entering {} remoteInfo: {}", invocationContext.getMethod(), remoteInfo);
            long ts = System.currentTimeMillis();
            Object ret = invocationContext.proceed();
            ts = System.currentTimeMillis() - ts;
            log.trace("Exiting {}, ret={}, took={} ms. remoteInfo: {}", invocationContext.getMethod(), ret, ts,
                    remoteInfo);
            return ret;

        } catch (Throwable t) {

            String details = null;
            if (t instanceof ConstraintViolationException) {
                StringBuilder sb = new StringBuilder("Constraint violations: ");
                ConstraintViolationException cve = (ConstraintViolationException) t;
                for (ConstraintViolation cv : cve.getConstraintViolations()) {
                    sb.append("root bean =");
                    sb.append(cv.getRootBean());
                    sb.append(",leaf bean =");
                    sb.append(cv.getLeafBean());
                    sb.append(", path = ");
                    sb.append(cv.getPropertyPath());
                    sb.append(", message = ");
                    sb.append(cv.getMessage());
                    sb.append(", invalid value= ");
                    sb.append(cv.getInvalidValue());
                    sb.append("]");
                }
                details = sb.toString();
            }
            log.error("Exception in " + invocationContext.getMethod() + (details != null ? " details: " + details : ""),
                    t);
            throw t;
        }
    }
}
