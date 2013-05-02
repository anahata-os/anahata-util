/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.logging;

import com.anahata.util.web.remoteinfo.RemoteInfo;
import java.io.Serializable;
import javax.annotation.Resource;
import javax.ejb.SessionContext;
import javax.inject.Inject;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.MDC;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Logged
@Interceptor
public class LoggingInterceptor implements Serializable {
    @AroundInvoke
    public Object log(InvocationContext invocationContext) throws Exception {

        Logger log = org.slf4j.LoggerFactory.getLogger(invocationContext.getMethod().getDeclaringClass());
        
        try {
            
            log.trace("Entering {} params = {}", invocationContext.getMethod(), invocationContext.getParameters());
            long ts = System.currentTimeMillis();
            Object ret = invocationContext.proceed();
            ts = System.currentTimeMillis() - ts;
            log.trace("Exiting {}, took={} ms. ret={}", invocationContext.getMethod(), ts, ret);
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
