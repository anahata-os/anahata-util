package com.anahata.util.lang;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import org.junit.Test;

/**
 *
 * @author Robert Nagajek
 */
public class AnahataStringUtilsTest {
    /**
     * Test of removeIgnoreCase method, of class AnahataStringUtils.
     */
    @Test
    public void testRemoveIgnoreCase() {
        assertNull(AnahataStringUtils.removeIgnoreCase(null, null));
        assertNull(AnahataStringUtils.removeIgnoreCase(null, "Test"));
        assertEquals("Search", AnahataStringUtils.removeIgnoreCase("Search", null));
        assertEquals("The rain in  falls mainly on the plain", AnahataStringUtils.removeIgnoreCase("The rain in Spain falls mainly on the plain", "Spain"));
        assertEquals("The rain in  falls mainly on the plain", AnahataStringUtils.removeIgnoreCase("The rain in Spain falls mainly on the plain", "spain"));
        assertEquals("The rain in Spain falls mainly on the plain", AnahataStringUtils.removeIgnoreCase("The rain in Spain falls mainly on the plain", "Spain1"));
    }
}
