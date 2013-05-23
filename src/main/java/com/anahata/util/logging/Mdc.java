package com.anahata.util.logging;

import java.lang.annotation.*;
import javax.interceptor.InterceptorBinding;

/**
 * Allows automatically setting an MDC context for a method or class.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Inherited
@InterceptorBinding
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.TYPE})
public @interface Mdc {
    /**
     * @return The key for the MDC context.
     */
    String key();
    
    /**
     * @return The value for the MDC context. Defaults to an empty string.
     */
    String value() default "";
}
