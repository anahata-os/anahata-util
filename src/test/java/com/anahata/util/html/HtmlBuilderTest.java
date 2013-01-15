package com.anahata.util.html;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

/**
 *
 * @author Robert Nagajek
 */
public class HtmlBuilderTest {
    /**
     * Test of build method, of class HtmlBuilder.
     */
    @Test
    public void testBuild() {
        String html = new HtmlBuilder()
                .style("font-family: Arial;")
                .body("BOO")
                .build();
        assertEquals("<html><head></head><body style='font-family: Arial;'>BOO</body></html>", html);
    }
}
