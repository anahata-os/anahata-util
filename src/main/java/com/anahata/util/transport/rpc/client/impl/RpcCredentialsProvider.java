package com.anahata.util.transport.rpc.client.impl;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import javax.inject.Qualifier;
import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.*;

/**
 * A CDI qualifier that identifies a YAM database.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Qualifier
@Target({TYPE, METHOD, PARAMETER, FIELD})
@Retention(RUNTIME)
public @interface RpcCredentialsProvider {
}
