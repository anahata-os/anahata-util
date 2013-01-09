/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.ejb;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import javax.persistence.LockModeType;

/**
 * Method level annotation used by {@link ManagedParamsInterceptor} to indicate that 
 * all parameters are elegible to be converted to JPA managed entities.
 * 
 * @author Pablo Rodriguez Pina (pablo at anahata-it.com)
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ManagedParams {
    javax.persistence.LockModeType lockMode() default javax.persistence.LockModeType.NONE;
}
