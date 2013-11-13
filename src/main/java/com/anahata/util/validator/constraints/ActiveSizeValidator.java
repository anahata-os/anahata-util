package com.anahata.util.validator.constraints;

import com.anahata.util.model.Activatable;
import java.util.Collection;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import org.apache.commons.lang3.StringUtils;

/**
 * Validate that a collection has a given size of active elements. The collection must contain elements implementing
 * Activatable.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class ActiveSizeValidator implements ConstraintValidator<ActiveSize, Collection<? extends Activatable>> {
    private ActiveSize constraint;
    
    @Override
    public void initialize(final ActiveSize constraintAnnotation) {
        this.constraint = constraintAnnotation;
    }

    @Override
    public boolean isValid(final Collection<? extends Activatable> value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        
        int size = 0;
        
        for (Activatable item : value) {
            if (item.isActive()) {
                size++;
            }
        }
        
        if (size >= constraint.min() && size <= constraint.max()) {
            return true;
        }
        
        if (!StringUtils.isBlank(constraint.field())) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(constraint.message())
                    .addPropertyNode("#" + constraint.field())
                    .addConstraintViolation();
        }
        
        return false;
    }
}
