package com.anahata.util.model.financial;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import javax.validation.Constraint;
import javax.validation.Payload;
import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.*;

/**
 * Validate the Money amount.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Documented
@Constraint(validatedBy = MoneyAmountValidator.class)
@Target({TYPE})
@Retention(RUNTIME)
public @interface MoneyAmount {
    String message() default "The amount is not valid";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
