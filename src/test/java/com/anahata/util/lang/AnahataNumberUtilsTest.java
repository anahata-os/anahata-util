package com.anahata.util.lang;

import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for AnahataNumberUtils.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class AnahataNumberUtilsTest {
    @Test
    public void testIsAssignableToNumber() {
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Integer.class, "5"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Integer.class, "-255"));
        assertFalse(AnahataNumberUtils.isAssignableToNumber(Integer.class, "53.2"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Integer.class, null));
        assertFalse(AnahataNumberUtils.isAssignableToNumber(Integer.class, "wer"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Long.class, "5"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Long.class, "5234234234"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Long.class, null));
        assertFalse(AnahataNumberUtils.isAssignableToNumber(Long.class, "wer"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Float.class, "5"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Float.class, "-255"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Float.class, "53.2"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Float.class, null));
        assertFalse(AnahataNumberUtils.isAssignableToNumber(Float.class, "wer"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Double.class, "5"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Double.class, "-255"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Double.class, "53.2"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(Double.class, null));
        assertFalse(AnahataNumberUtils.isAssignableToNumber(Double.class, "wer"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(BigDecimal.class, "5"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(BigDecimal.class, "-255"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(BigDecimal.class, "53.2"));
        assertTrue(AnahataNumberUtils.isAssignableToNumber(BigDecimal.class, null));
        assertFalse(AnahataNumberUtils.isAssignableToNumber(BigDecimal.class, "wer"));
    }
}
