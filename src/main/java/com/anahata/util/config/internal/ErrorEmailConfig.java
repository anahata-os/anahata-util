package com.anahata.util.config.internal;

import com.anahata.util.props.StructuredProperties;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import lombok.Getter;

/**
 * Error emails configuration for anahata-util. Requires the following properties to be presented by
 * ApplicationPropertiesFactory:
 * 
 * <ul>
 *   <li>anahatautil.erroremail.host</li>
 *   <li>anahatautil.erroremail.smtpport</li>
 *   <li>anahatautil.erroremail.user</li>
 *   <li>anahatautil.erroremail.password</li>
 *   <li>anahatautil.erroremail.from</li>
 *   <li>anahatautil.erroremail.to</li>
 * </ul>
 *
 * @author Robert Nagajek
 */
@ApplicationScoped
@Getter
public class ErrorEmailConfig {
    private static final String PROPS_PREFIX = "erroremail";
    
    @Inject
    private ApplicationPropertiesFactory appProps;

    private String errorEmailHost;

    private int errorEmailSmtpPort;

    private String errorEmailUser;

    private String errorEmailPassword;

    private String errorEmailFrom;

    private String errorEmailTo;

    @PostConstruct
    void postConstruct() {
        final StructuredProperties props = new StructuredProperties(appProps.getAppProperties(),
                ApplicationPropertiesFactory.ANAHATA_UTIL_PROPS_PREFIX, PROPS_PREFIX);
        errorEmailHost = props.getString("host");
        errorEmailSmtpPort = props.getInteger("smtpport");
        errorEmailUser = props.getString("user");
        errorEmailPassword = props.getString("password");
        errorEmailFrom = props.getString("from");
        errorEmailTo = props.getString("to");
    }
}
