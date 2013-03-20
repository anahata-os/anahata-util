package com.anahata.util.sysparam;

import com.anahata.util.props.AppProperties;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import lombok.Getter;

/**
 * Configuration for anahata-util.
 *
 * @author Robert Nagajek
 */
@ApplicationScoped
@Getter
public class AnahataUtilConfig {
    @Inject
    private ApplicationProperties appProps;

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
        final AppProperties props = new AppProperties(appProps.getAppProperties());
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
