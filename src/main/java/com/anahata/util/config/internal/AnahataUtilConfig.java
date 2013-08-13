package com.anahata.util.config.internal;

import com.anahata.util.props.StructuredProperties;
import java.io.Serializable;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import lombok.Getter;

/**
 * Configuration for anahata-util. Currently has no items.
 *
 * @author Robert Nagajek
 */
@ApplicationScoped
public class AnahataUtilConfig implements Serializable {
    @Inject
    private ApplicationPropertiesFactory appProps;
    
    @Getter
    private String nonJwsApplicationUrl;
    
    @Getter
    private String autoLoginUser;
    
    @Getter
    private String autoLoginPassword;
    
    @PostConstruct
    void postConstruct() {
        final StructuredProperties props = new StructuredProperties(appProps.getAppProperties(),
                AnahataUtilConstants.ANAHATA_UTIL_PROPS_PREFIX);
        nonJwsApplicationUrl = props.getString("nonjws.application.url");
        autoLoginUser = props.getString("security.autologin.user", null);
        autoLoginPassword = props.getString("security.autologin.password", null);
    }
}
