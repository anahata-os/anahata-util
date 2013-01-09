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
 * Parameter level annotation used by {@link ManagedParamsInterceptor} to indicate that the parameter must be converted
 * to a managed entity.
 * 
 * @author Pablo Rodriguez Pina (pablo at anahata-it.com)
 */
@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
public @interface ManagedParam {
    javax.persistence.LockModeType lockMode() default javax.persistence.LockModeType.NONE;
}
