package com.anahata.util.jpa.eclipselink;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import javax.inject.Qualifier;
import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.*;

/**
 * A CDI qualifier that identifies a detailed copygroup.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Qualifier
@Target({TYPE, METHOD, PARAMETER, FIELD})
@Retention(RUNTIME)
public @interface DetailedCopyGroup {
    static final String DEFAULT = "default";

    Class baseEntity();

    String variant() default DEFAULT;
}
