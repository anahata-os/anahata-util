/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.application;

import com.anahata.util.env.ApplicationEnvironment;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author pablo
 */
public class ApplicationUtilsTest {
    public ApplicationUtilsTest() {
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
     * Test of makeApplicationTitle method, of class ApplicationUtils.
     */
    @Test
    public void testDot0Dot0() {
        System.out.println("makeApplicationTitle");
        
        String applicationName = "Yarayara";
        String mavenVersion = "1.2.3";
        String buildNumber = "108";
        ApplicationEnvironment environment = ApplicationEnvironment.BUILD;
        
        //test basics
        String expResult = environment.toString() + " " + applicationName + " v" + mavenVersion+ " b" + buildNumber;
        String result = ApplicationUtils.makeApplicationTitle(applicationName, mavenVersion, buildNumber, environment);
        
        assertEquals(expResult, result);
        
        //test Beta for SNAPSHOT
        mavenVersion = "1.1.1-SNAPSHOT";
        expResult = environment.toString() + " " + applicationName + " v1.1.1-Beta b" + buildNumber;
        result = ApplicationUtils.makeApplicationTitle(applicationName, mavenVersion, buildNumber, environment);
        
        assertEquals(expResult, result);
        
        //test drop last zero
        mavenVersion = "1.1.0";
        expResult = environment.toString() + " " + applicationName + " v1.1 b" + buildNumber;
        result = ApplicationUtils.makeApplicationTitle(applicationName, mavenVersion, buildNumber, environment);
        assertEquals(expResult, result);
        
        //Test no env name or build number in prod
        environment = ApplicationEnvironment.PROD;        
        expResult = applicationName + " v1.1";
        result = ApplicationUtils.makeApplicationTitle(applicationName, mavenVersion, buildNumber, environment);
        assertEquals(expResult, result);
        
        
        
    }
}
