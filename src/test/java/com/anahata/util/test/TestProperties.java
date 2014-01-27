package com.anahata.util.test;

import com.anahata.util.config.internal.ApplicationPropertiesFactory;
import java.util.Properties;
import lombok.Getter;

/**
 * Unit test properties.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class TestProperties implements ApplicationPropertiesFactory {
    @Getter
    private static final Properties props = new Properties();

    @Override
    public Properties getAppProperties() {
        return props;
    }
}
