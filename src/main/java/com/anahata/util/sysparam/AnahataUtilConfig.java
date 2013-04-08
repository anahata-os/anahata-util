package com.anahata.util.sysparam;

import com.anahata.util.props.StructuredProperties;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import lombok.Getter;

/**
 * Configuration for anahata-util. Requires the following properties to be presented by ApplicationProperties:
 * 
 * <ul>
 *   <li>anahatautil.erroremail.host</li>
 *   <li>anahatautil.erroremail.smtpport</li>
 *   <li>anahatautil.erroremail.user</li>
 *   <li>anahatautil.erroremail.password</li>
 *   <li>anahatautil.erroremail.from</li>
 *   <li>anahatautil.erroremail.to</li>
 *   <li>anahatautil.auspost.api.key</li>
 *   <li>anahatautil.jfx.message.growl.fadein.millis</li>
 *   <li>anahatautil.jfx.message.growl.fadeout.millis</li>
 *   <li>anahatautil.jfx.message.growl.pause.millis</li>
 * </ul>
 *
 * @author Robert Nagajek
 */
@ApplicationScoped
@Getter
public class AnahataUtilConfig {
    @Inject
    private ApplicationPropertiesFactory appProps;

    private String errorEmailHost;

    private int errorEmailSmtpPort;

    private String errorEmailUser;

    private String errorEmailPassword;

    private String errorEmailFrom;

    private String errorEmailTo;

    private double messageGrowlFadeInMillis;

    private double messageGrowlFadeOutMillis;

    private double messageGrowlPauseMillis;

    private String ausPostApiKey;

    @PostConstruct
    void postConstruct() {
        final StructuredProperties props = new StructuredProperties(appProps.getAppProperties());
        errorEmailHost = props.getString("anahatautil.erroremail.host");
        errorEmailSmtpPort = props.getInteger("anahatautil.erroremail.smtpport");
        errorEmailUser = props.getString("anahatautil.erroremail.user");
        errorEmailPassword = props.getString("anahatautil.erroremail.password");
        errorEmailFrom = props.getString("anahatautil.erroremail.from");
        errorEmailTo = props.getString("anahatautil.erroremail.to");
        ausPostApiKey = props.getString("anahatautil.auspost.api.key");
        messageGrowlFadeInMillis = props.getDouble("anahatautil.jfx.message.growl.fadein.millis");
        messageGrowlFadeOutMillis = props.getDouble("anahatautil.jfx.message.growl.fadeout.millis");
        messageGrowlPauseMillis = props.getDouble("anahatautil.jfx.message.growl.pause.millis");
    }
}
