package com.anahata.util.config.internal;

import com.anahata.util.props.StructuredProperties;
import java.io.Serializable;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import lombok.Getter;

/**
 * General configuration for anahata-util. Requires the following properties to be presented by
 * ApplicationPropertiesFactory:
 * 
 * <ul>
 *   <li>anahatautil.auspost.api.key</li>
 * </ul>
 *
 * @author Robert Nagajek
 */
@ApplicationScoped
@Getter
public class AnahataUtilConfig implements Serializable {
    @Inject
    private ApplicationPropertiesFactory appProps;

    private String ausPostApiKey;
    
    @PostConstruct
    void postConstruct() {
        final StructuredProperties props = new StructuredProperties(appProps.getAppProperties(),
                ApplicationPropertiesFactory.ANAHATA_UTIL_PROPS_PREFIX);
        ausPostApiKey = props.getString("auspost.api.key");
    }
}
