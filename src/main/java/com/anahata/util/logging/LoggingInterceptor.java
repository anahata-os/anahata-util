package com.anahata.util.logging;

import java.io.Serializable;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

/**
 * Intercept logging to log entry / exit of methods. If any Java Bean Validation constraint violations are encountered,
 * these are logged.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Logged
@Interceptor
public class LoggingInterceptor implements Serializable {
    @AroundInvoke
    public Object log(InvocationContext invocationContext) throws Exception {
        final Class<? extends Object> targetClass = invocationContext.getTarget().getClass();
        Mdc mdc = targetClass.getAnnotation(Mdc.class);

        if (mdc != null) {
            MDC.put(mdc.key(), mdc.value());
        } else {
            if (invocationContext.getMethod() != null) {
                mdc = invocationContext.getMethod().getAnnotation(Mdc.class);

                if (mdc != null) {
                    MDC.put(mdc.key(), mdc.value());
                }
            }
        }

        Logger log = LoggerFactory.getLogger(targetClass);

        try {
            log.trace("Entering {} params = {}", invocationContext.getMethod(), invocationContext.getParameters());
            long ts = System.currentTimeMillis();
            Object ret = invocationContext.proceed();
            ts = System.currentTimeMillis() - ts;
            log.trace("Exiting {}, took={} ms. ret={}", invocationContext.getMethod(), ts, ret);
            return ret;
        } catch (Throwable t) {
            String details = null;
            for (Throwable t1 : ExceptionUtils.getThrowableList(t)) {
                if (t1 instanceof ConstraintViolationException) {
                    StringBuilder sb = new StringBuilder("Constraint violations: ");
                    ConstraintViolationException cve = (ConstraintViolationException)t1;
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
            }

            log.error("Exception in " + invocationContext.getMethod() + (details != null ? " details: " + details : ""),
                    t);
            throw t;
        } finally {
            if (mdc != null) {
                MDC.clear();
            }
        }
    }
}
