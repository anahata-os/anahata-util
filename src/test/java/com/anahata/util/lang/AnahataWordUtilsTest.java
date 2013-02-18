package com.anahata.util.lang;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class AnahataWordUtilsTest {
    /**
     * Test of capitalizeNames method, of class AnahataWordUtils.
     */
    @Test
    public void testCapitalizeNames() {
        assertEquals("Joe Bloggs", AnahataWordUtils.capitalizeNames("JOE BLOGGS"));
        assertEquals("Ronald McDonald", AnahataWordUtils.capitalizeNames("RONALD MCDONALD"));
        assertEquals("Ronald Mc Donald", AnahataWordUtils.capitalizeNames("RONALD MC DONALD"));
        assertEquals("Joseph O'Brien", AnahataWordUtils.capitalizeNames("JOSEPH O'BRIEN"));
    }
}
