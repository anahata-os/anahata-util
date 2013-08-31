package com.anahata.util.validation;

import java.util.Set;
import javax.inject.Inject;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import javax.validation.Validator;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class AnahataValidate {
    @Inject
    private Validator validator;

    public <T> void isValid(T o, Class... groups) throws ConstraintViolationException {
        Set<ConstraintViolation<T>> ret = validator.validate(o, groups);
        throw new ConstraintViolationException(ret);
    }
}
