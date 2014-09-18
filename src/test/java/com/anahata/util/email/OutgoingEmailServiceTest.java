/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.email;

import com.anahata.util.config.OutgoingEmailConfig;
import java.util.Properties;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.apache.commons.mail.EmailException;
import org.junit.*;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Slf4j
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

//
//        URL emailURL = getClass().getResource("email.html");
//        File emailFile = new File(emailURL.toURI());
//        File imagesFolder = emailFile.getParentFile();
        Properties props = new Properties();
        props.load(getClass().getResource("outgoingemail.properties").openStream());
//        String body = FileUtils.readFileToString(emailFile);

        byte[] content = IOUtils.toByteArray(getClass().getResource("zippedemailcontent.zip"));
        OutgoingEmailService os = new OutgoingEmailService(new OutgoingEmailConfig(props, "outgoing.email"));
        Email email = new Email();
        email.setFrom("pablo@anahata-it.com.au");
        email.getTo().add("AAAA3gcJEgQA@appmaildev.com");
        email.setSubject("test");
        email.setZippedContent(content);
        try {
            os.sendEmail(email);
        } catch (EmailException e) {
            e.printStackTrace();
        }

        //os.sendEmail("pablo@anahata-it.com.au", "unit-test", content, "pablo@anahata-it.com.au");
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
