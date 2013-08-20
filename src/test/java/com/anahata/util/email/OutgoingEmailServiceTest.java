/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.email;

import com.anahata.util.config.OutgoingEmailConfig;
import java.io.File;
import java.net.URL;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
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
public class OutgoingEmailServiceTest {
    public OutgoingEmailServiceTest() {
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
     * Test of sendEmail method, of class OutgoingEmailService.
     */
    @Test
    public void testImageReplacingRegExp() throws Exception {

        Object o = new com.sun.mail.handlers.image_jpeg();
        URL location = o.getClass().getProtectionDomain().getCodeSource().getLocation();
        System.out.println(
                "---------\n" + o.getClass().getName() + ".getProtectionDomain().getCodeSource().getLocation():" + location.toString());

        URL emailURL = getClass().getResource("email.html");
        File emailFile = new File(emailURL.toURI());
        File imagesFolder = emailFile.getParentFile();
        Properties props = new Properties();
        props.load(getClass().getResource("outgoingemail.properties").openStream());
        String body = FileUtils.readFileToString(emailFile);
        OutgoingEmailService os = new OutgoingEmailService(new OutgoingEmailConfig(props, "outgoing.email"));
        os.sendEmail("pablo@anahata-it.com.au", "unit-test", body, "pablo@anahata-it.com.au", imagesFolder);
    }

    @Test
    public void testSendEmail_4args() throws Exception {
    }

    @Test
    public void testSendEmail_6args() throws Exception {
    }

    @Test
    public void testGetConfig() {
    }
}
