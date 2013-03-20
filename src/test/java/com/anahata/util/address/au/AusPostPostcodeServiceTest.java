/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.address.au;

import java.util.List;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class AusPostPostcodeServiceTest {
    public AusPostPostcodeServiceTest() {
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
     * Integration test to test web service is up.
     */
    @Test
    public void testLookupLocality() {
        AusPostPostcodeService instance = new AusPostPostcodeService("6b91b9da-21ac-42f7-9c56-94cf3a15c022");
        for (int i = 0; i < 10; i++) {
            System.out.println("lookupLocality");
            String locality = "Parker";
            String state = "";
            List expResult = null;
            List result = instance.lookupLocality(locality, state);
            System.out.println("result= " + result);
        }

    }
}
