package com.anahata.util.model.financial;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Currency;
import java.util.List;
import java.util.Locale;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for Money.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class MoneyTest {
    private static final Currency CURRENCY = Currency.getInstance("AUD");
    
    @Test
    public void testAdd() {
        assertEquals(new BigDecimal("262.62"), money("250.25").add(money("12.37")).getAmount());
        Money money = new Money("123.45");
        money.setAmount(null);
        assertEquals(new BigDecimal("67.89"), money.add(new Money("67.89")).getAmount());
        assertEquals(new BigDecimal("67.89"), new Money("67.89").add(money).getAmount());
    }

    @Test
    public void testSum() {
        List<Money> moneys = new ArrayList<>();
        moneys.add(new Money("123.45"));
        Money money = new Money("1.00");
        money.setAmount(null);
        moneys.add(money);
        moneys.add(new Money("50.23"));
        assertEquals(new BigDecimal("173.68"), Money.sum(moneys, Currency.getInstance(Locale.getDefault())).getAmount());
    }
    
    @Test
    public void testSubtract() {
        assertEquals(new BigDecimal("237.88"), money("250.25").subtract(money("12.37")).getAmount());
    }

    @Test
    public void testMultiply() {
        assertEquals(new BigDecimal("1251.25"), money("250.25").multiply(5).getAmount());
        assertEquals(new BigDecimal("3095.59"), money("250.25").multiply(new BigDecimal("12.37")).getAmount());
    }

    @Test
    public void testDivide() {
        Money[] money = money("100.00").divide(3);
        assertEquals(new BigDecimal("33.34"), money[0].getAmount());
        assertEquals(new BigDecimal("33.33"), money[1].getAmount());
        assertEquals(new BigDecimal("33.33"), money[2].getAmount());
    }

    @Test
    public void testNegate() {
        assertEquals(new BigDecimal("-12.37"), money("12.37").negate().getAmount());
    }

    @Test
    public void testGreaterThan() {
        assertTrue(money("12.37").greaterThan(money("12.36")));
        assertFalse(money("12.37").greaterThan(money("12.37")));
        assertFalse(money("12.37").greaterThan(money("12.38")));
    }

    @Test
    public void testLessThan() {
        assertTrue(money("12.37").lessThan(money("12.38")));
        assertFalse(money("12.37").lessThan(money("12.37")));
        assertFalse(money("12.37").lessThan(money("12.36")));
    }

    @Test
    public void testCompareTo() {
        assertEquals(-1, money("12.37").compareTo(money("12.38")));
        assertEquals(0, money("12.37").compareTo(money("12.37")));
        assertEquals(1, money("12.37").compareTo(money("12.36")));
    }

    @Test
    public void testEquals() {
        assertTrue(money("12.37").equals(money("12.37")));
        assertFalse(money("12.37").equals(money("12.36")));
        assertFalse(money("12.37").equals(new Money("12.37", Currency.getInstance("USD"), RoundingMode.HALF_EVEN)));
    }
    
    @Test
    public void testToString() {
        assertEquals("135,26 €", new Money("135.26", Currency.getInstance("EUR")).toString());
        assertEquals("$135.26", new Money("135.26", Currency.getInstance("AUD")).toString());
    }
    
    @Test
    public void testSetAmount() {
        Money money = new Money("123.45", Currency.getInstance("AUD"));
        money.setAmount(new BigDecimal("67.8912"));
        assertEquals(new BigDecimal("67.89"), money.getAmount());
    }
    
    private Money money(String amount) {
        return new Money(amount, CURRENCY);
    }
}
