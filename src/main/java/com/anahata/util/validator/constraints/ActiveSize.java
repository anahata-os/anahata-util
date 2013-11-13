package com.anahata.util.validator.constraints;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import javax.validation.Constraint;
import javax.validation.Payload;
import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.*;

/**
 * Validate that a collection has a given size of active elements. The collection must contain elements implementing
 * Activatable.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Documented
@Constraint(validatedBy = ActiveSizeValidator.class)
@Target({METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER})
@Retention(RUNTIME)
public @interface ActiveSize {
    String message() default "{javax.validation.constraints.Size.message}";

    /**
     * @return size the element must be higher or equal to
     */
    int min() default 0;

    /**
     * @return size the element must be lower or equal to
     */
    int max() default Integer.MAX_VALUE;

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    /**
     * @return The field the assert applies to. If not provided, no field is assigned.
     */
    String field() default "";
}
