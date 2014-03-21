package com.anahata.util.validator.constraints;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import javax.validation.Constraint;
import javax.validation.Payload;
import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.*;

/**
 * Assert a method returning true. This is similar to the standard version, except that a target field name can be
 * passed in, and it only applies to methods. The generated node name in the validation path will have a # prefixed to
 * it, to identify it as part of a method.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Documented
@Constraint(validatedBy = AssertFieldTrueValidator.class)
@Target(value = {METHOD})
@Retention(RUNTIME)
public @interface AssertFieldTrue {
    String message() default "{javax.validation.constraints.AssertTrue.message}";
    
    Class<?>[] groups() default {};
    
    Class<? extends Payload>[] payload() default {};
    
    /**
     * @return The field the assert applies to. If not provided, no field is assigned.
     */
    String field() default "";
}
