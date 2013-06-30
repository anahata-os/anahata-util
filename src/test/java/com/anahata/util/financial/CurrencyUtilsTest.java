package com.anahata.util.financial;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for CurrencyUtil.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class CurrencyUtilsTest {
    @Test
    public void testGetCurrencyFormat() {
        assertEquals("135,26 €", CurrencyUtils.getCurrencyFormat("EUR").format(135.26));
        assertEquals("$135.26", CurrencyUtils.getCurrencyFormat("AUD").format(135.26));
        assertEquals("$135.26", CurrencyUtils.getCurrencyFormat("USD").format(135.26));
    }
}
