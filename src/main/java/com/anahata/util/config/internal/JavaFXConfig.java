package com.anahata.util.config.internal;

import com.anahata.util.props.StructuredProperties;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import lombok.Getter;

/**
 * JavaFX configuration for anahata-util. Requires the following properties to be presented by
 * ApplicationPropertiesFactory:
 * 
 * <ul>
 *   <li>anahatautil.jfx.message.growl.fadein.millis</li>
 *   <li>anahatautil.jfx.message.growl.fadeout.millis</li>
 *   <li>anahatautil.jfx.message.growl.pause.millis</li>
 *   <li>anahatautil.jfx.icon.delete</li>
 * </ul>
 *
 * @author Robert Nagajek
 */
@ApplicationScoped
@Getter
public class JavaFXConfig {
    private static final String PROPS_PREFIX = "jfx";
    
    @Inject
    private ApplicationPropertiesFactory appProps;

    private double messageGrowlFadeInMillis;

    private double messageGrowlFadeOutMillis;

    private double messageGrowlPauseMillis;

    private String deleteIcon;
    
    @PostConstruct
    void postConstruct() {
        final StructuredProperties props = new StructuredProperties(appProps.getAppProperties(),
                ApplicationPropertiesFactory.ANAHATA_UTIL_PROPS_PREFIX, PROPS_PREFIX);
        messageGrowlFadeInMillis = props.getDouble("message.growl.fadein.millis");
        messageGrowlFadeOutMillis = props.getDouble("message.growl.fadeout.millis");
        messageGrowlPauseMillis = props.getDouble("message.growl.pause.millis");
        deleteIcon = props.getString("icon.delete");
    }
}
