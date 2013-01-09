package com.anahata.util.logging.test;

import com.anahata.util.logging.JULUtils;
import com.anahata.util.logging.JavaSELogConfigUtils;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 *
 *
 * @author pablo
 */
public class JavaSELogUtilsTest {

    /**
     * Loads logging properties file.
     * @throws Exception
     */
    @BeforeClass
    public static void setUpClass() throws Exception {
        
        JavaSELogConfigUtils.readConfiguration(JavaSELogUtilsTest.class.getResourceAsStream("logging.properties"));
        
    }

    /**
     * Test of entering method, of class Log.
     */
    @Test
    public void testEntering() {

        JULUtils.entering();
        
        //Console should show:
        //Aug 19, 2011 9:42:35 PM com.anahata.commons.logging.JavaSELogUtilsTest testEntering
        //FINER: ENTRY

    }

    /**
     * Test of entering method, of class Log.
     */
    @Test
    public void testEnteringObjectArr() {


        Object[] params = {"param1", "param2"};

        JULUtils.getLogger().fine("HI THERE");
        JULUtils.getLogger().exiting("aaa", "bbb");

        JULUtils.entering(params);
        
        //Console should show:
        //Aug 19, 2011 9:42:35 PM com.anahata.commons.logging.JavaSELogUtilsTest testEntering
        //FINER: ENTRY param1 param2

    }
}
