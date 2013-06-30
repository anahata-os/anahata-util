package com.anahata.util.model.company;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Robert Nagajek
 */
public class AbnTest {
    /**
     * Test of validate method, of class Abn.
     */
    @Test
    public void testValidate() {
        assertTrue(Abn.validate("88 007 556 256"));
    }
    
    @Test
    public void testToString() {
        assertEquals("88 007 556 256", new Abn("88 007 556 256").toString());
        assertEquals("88 007 556 256", new Abn("88007556256").toString());
    }
}
