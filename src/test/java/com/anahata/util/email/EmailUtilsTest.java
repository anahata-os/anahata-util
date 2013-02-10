package com.anahata.util.email;

import com.anahata.test.AnahataAssert;
import java.util.Arrays;
import java.util.List;
import org.junit.Test;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class EmailUtilsTest {
    /**
     * Test of parseEmailAddresses method, of class EmailUtils.
     */
    @Test
    public void testParseEmailAddresses() {
        List<String> emails = EmailUtils.parseEmailAddresses("boo hoo test@blah.com email:robert@somewhere.com pablo@anahata-it.com.au");
        List<String> expected = Arrays.asList("test@blah.com", "robert@somewhere.com", "pablo@anahata-it.com.au");
        AnahataAssert.assertCollectionEquals(expected, emails);
    }
}
