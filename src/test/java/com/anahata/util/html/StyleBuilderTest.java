package com.anahata.util.html;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

/**
 *
 * @author Robert Nagajek
 */
public class StyleBuilderTest {
    /**
     * Test of build method, of class StyleBuilder.
     */
    @Test
    public void testBuild() {
        String style = new StyleBuilder()
                .style("font-weight", "bold")
                .stylePx("width", 150)
                .style("missing", null)
                .stylePx("missingPx", null)
                .build();
        assertEquals("font-weight: bold;width: 150px;", style);
    }
}
