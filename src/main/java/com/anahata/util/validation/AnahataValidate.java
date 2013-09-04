package com.anahata.util.validation;

import com.anahata.util.cdi.Cdi;
import java.util.Set;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import javax.validation.Validator;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class AnahataValidate {
    public static <T> void isValid(T o, Class... groups) throws ConstraintViolationException {
        Set<ConstraintViolation<T>> ret = Cdi.get(Validator.class).validate(o, groups);
        if (ret != null && !ret.isEmpty()) {
            throw new ConstraintViolationException(ret);
        }
    }
}
