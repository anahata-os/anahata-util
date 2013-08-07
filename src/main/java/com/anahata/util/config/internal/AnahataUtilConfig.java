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
@Getter
public class AnahataUtilConfig implements Serializable {
    @Inject
    private ApplicationPropertiesFactory appProps;

    @PostConstruct
    void postConstruct() {
        final StructuredProperties props = new StructuredProperties(appProps.getAppProperties(),
                ApplicationPropertiesFactory.ANAHATA_UTIL_PROPS_PREFIX);
    }
}
