package com.anahata.util.model.location;

import org.junit.*;
import static org.junit.Assert.*;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class CountryTest {
    public CountryTest() {
    }

    @BeforeClass
    public static void setUpClass() {
    }

    @AfterClass
    public static void tearDownClass() {
    }

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }

    /**
     * Test of forName method, of class Country.
     */
    @Test
    public void testForName() {
        System.out.println("forName");
        String name = "SpaIN";
        Country expResult = Country.ES;
        Country result = Country.forName(name);
        assertEquals(expResult, result);

    }

    /**
     * Test of forIso3Code method, of class Country.
     */
    @Test
    public void testForIso3Code() {
        System.out.println("forIso3Code");
        String iso3Code = "AUS";
        Country expResult = Country.AU;
        Country result = Country.forIso3Code(iso3Code);
        assertEquals(expResult, result);

    }
}
