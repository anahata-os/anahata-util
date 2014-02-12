/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.props;

import java.util.List;
import java.util.Properties;
import org.junit.Test;
import static com.anahata.test.AnahataAssert.*;
import static org.junit.Assert.*;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class StructuredPropertiesTest {
    @Test
    public void testGetStringList() {
        Properties props = new Properties();
        props.put("yam.themes.Dark", "dark");
        props.put("yam.themes.Light", "light");
        StructuredProperties sprops = new StructuredProperties(props, "yam");
        List<StructuredPropertyEntry<String>> themes = sprops.getStringList("themes");
        assertNotNull(themes);
        assertEquals(2, themes.size());
        assertCollectionContains(new StructuredPropertyEntry<>("Dark", "dark"), themes);
    }
}
